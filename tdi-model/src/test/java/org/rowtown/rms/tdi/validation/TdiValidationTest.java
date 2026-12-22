package org.rowtown.rms.tdi.validation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.Diagnostician;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.rowtown.rms.tdi.TimingDataInterchangeFactory;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingMethod;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRegatta;

class TdiValidationTest {

	private static final TimingDataInterchangeFactory F = TimingDataInterchangeFactory.eINSTANCE;

	private static TimingRace race(TimingRegatta regatta, String name, String eventId, String raceId) {
		TimingRace race = F.createTimingRace();
		race.setName(name);
		race.setEventId(eventId);
		race.setRaceId(raceId);
		regatta.getTimingRace().add(race);
		return race;
	}

	@Test
	void aNewRaceHasNoTimingMethodUntilOneIsSet() {
		TimingRace race = F.createTimingRace();
		assertFalse(race.isSetTimingMethod());
		race.setTimingMethod(TimingMethod.SPLIT_FINISH);
		assertTrue(race.isSetTimingMethod(), "splitFinish, the first literal, still counts as set");
		race.unsetTimingMethod();
		assertFalse(race.isSetTimingMethod());
	}

	@Test
	void theFeatureIsRequiredAndUnsettable() {
		var feature = TimingDataInterchangePackage.Literals.TIMING_RACE__TIMING_METHOD;
		assertTrue(feature.isUnsettable());
		assertTrue(feature.isRequired());
	}

	@Test
	void racesWithoutATimingMethodAreErrorsNamingTheRace() {
		TimingRegatta regatta = F.createTimingRegatta();
		race(regatta, "Men's 8+ Final", "M8", "F").setTimingMethod(TimingMethod.SPLIT_FINISH);
		race(regatta, "Women's 1x Heat", "W1x", "H1");
		race(regatta, null, "M2-", "H2");

		List<String> errors = TdiValidation.errors(regatta);
		assertEquals(2, errors.size());
		assertTrue(errors.get(0).contains("\"Women's 1x Heat\" (W1x/H1)"), errors.get(0));
		assertTrue(errors.get(1).contains("M2-/H2"), errors.get(1));

		var thrown = assertThrows(TdiValidation.InvalidTdiException.class,
				() -> TdiValidation.requireTimingMethods(regatta));
		assertEquals(2, thrown.races().size());
		assertTrue(thrown.getMessage().contains("Women's 1x Heat"), thrown.getMessage());
	}

	@Test
	void aRegattaWhoseRacesAllHaveATimingMethodIsValid() {
		TimingRegatta regatta = F.createTimingRegatta();
		race(regatta, "A", "E", "1").setTimingMethod(TimingMethod.SPLIT_FINISH);
		race(regatta, "B", "E", "2").setTimingMethod(TimingMethod.EVEN_START);
		assertTrue(TdiValidation.errors(regatta).isEmpty());
		TdiValidation.requireTimingMethods(regatta);
	}

	@Test
	void emfsOwnDiagnosticianReportsTheMissingMethod() {
		TimingRegatta regatta = F.createTimingRegatta();
		race(regatta, "Unspecified", "E", "1");
		assertEquals(Diagnostic.ERROR, Diagnostician.INSTANCE.validate(regatta).getSeverity());
		regatta.getTimingRace().get(0).setTimingMethod(TimingMethod.SPLIT_FINISH);
		assertEquals(Diagnostic.OK, Diagnostician.INSTANCE.validate(regatta).getSeverity());
	}

	@Test
	void xmiKeepsSplitFinishAndLeavesAnUnspecifiedMethodOut() throws IOException {
		TimingRegatta regatta = F.createTimingRegatta();
		race(regatta, "Split", "E", "1").setTimingMethod(TimingMethod.SPLIT_FINISH);
		race(regatta, "Unspecified", "E", "2");

		String xmi = save(regatta);
		assertTrue(xmi.contains("timingMethod=\"splitFinish\""), xmi);

		TimingRegatta read = load(xmi);
		assertTrue(read.getTimingRace().get(0).isSetTimingMethod());
		assertEquals(TimingMethod.SPLIT_FINISH, read.getTimingRace().get(0).getTimingMethod());
		assertFalse(read.getTimingRace().get(1).isSetTimingMethod());
		assertEquals(List.of(read.getTimingRace().get(1)), TdiValidation.racesWithoutTimingMethod(read));
	}

	private static ResourceSet resourceSet() {
		ResourceSet set = new ResourceSetImpl();
		set.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
		set.getPackageRegistry().put(TimingDataInterchangePackage.eNS_URI, TimingDataInterchangePackage.eINSTANCE);
		return set;
	}

	private static String save(TimingRegatta regatta) throws IOException {
		Resource resource = resourceSet().createResource(URI.createURI("memory:/out.tdi"));
		resource.getContents().add(regatta);
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		resource.save(out, Map.of());
		return out.toString(StandardCharsets.UTF_8);
	}

	private static TimingRegatta load(String xmi) throws IOException {
		Resource resource = resourceSet().createResource(URI.createURI("memory:/in.tdi"));
		resource.load(new ByteArrayInputStream(xmi.getBytes(StandardCharsets.UTF_8)), Map.of());
		return (TimingRegatta) resource.getContents().get(0);
	}
}
