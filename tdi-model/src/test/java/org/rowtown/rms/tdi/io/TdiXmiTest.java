package org.rowtown.rms.tdi.io;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EClassifier;
import org.eclipse.emf.ecore.EStructuralFeature;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.junit.jupiter.api.Test;
import org.rowtown.rms.tdi.CrewIdentification;
import org.rowtown.rms.tdi.Crossing;
import org.rowtown.rms.tdi.RaceCrewIdentifier;
import org.rowtown.rms.tdi.TimeCapture;
import org.rowtown.rms.tdi.TimingDataInterchangeFactory;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingMethod;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRacingCrew;
import org.rowtown.rms.tdi.TimingRegatta;
import org.rowtown.rms.tdi.TimingStation;
import org.rowtown.rms.tdi.validation.TdiValidation;

class TdiXmiTest {

	private static final TimingDataInterchangeFactory F = TimingDataInterchangeFactory.eINSTANCE;

	/** A start list and one crossing, every defaulted attribute left at its default, one race without a method. */
	private static TimingRegatta regatta() {
		TimingRegatta regatta = F.createTimingRegatta();
		TimingStation station = F.createTimingStation();
		station.setId("station-finish");
		regatta.getTimingStation().add(station);

		TimingRace specified = F.createTimingRace();
		specified.setRaceId("R1");
		specified.setTimingMethod(TimingMethod.SPLIT_FINISH);
		TimingRacingCrew crew = F.createTimingRacingCrew();
		crew.setBowOrLaneNumber(1);
		specified.getTimingRacingCrew().add(crew);
		regatta.getTimingRace().add(specified);

		TimingRace unspecified = F.createTimingRace();
		unspecified.setRaceId("R2");
		unspecified.setName("Unspecified");
		regatta.getTimingRace().add(unspecified);

		Crossing crossing = F.createCrossing();
		TimeCapture capture = F.createTimeCapture();
		capture.setTime(0L);
		crossing.setTimeCapture(capture);
		CrewIdentification identification = F.createCrewIdentification();
		RaceCrewIdentifier identifier = F.createRaceCrewIdentifier();
		identifier.setId(0);
		identification.setIdentifier(identifier);
		crossing.setIdentification(identification);
		station.getCrossing().add(crossing);
		return regatta;
	}

	@Test
	void theSavedFileSpellsOutTheDefaultedAttributes() throws IOException {
		String xmi = save(regatta());
		for (String attribute : List.of("position=\"start\"", "versionId=\"Primary\"", "progressDistance=\"0.0\"",
				"captureStatus=\"expected\"", "publishStatus=\"unpublished\"", "time=\"0\"", "timeContent=\"timeOfDay\"",
				"id=\"0\"", "eligibilityStatus=\"eligible\"", "timingMethod=\"splitFinish\"")) {
			assertTrue(xmi.contains(attribute), attribute + " in\n" + xmi);
		}
		assertEquals(1, count(xmi, "timingMethod="), "only the race that has a method carries one:\n" + xmi);
	}

	@Test
	void anUnsetTimingMethodIsStillDetectedAfterASaveAndLoad() throws IOException {
		TimingRegatta read = load(save(regatta()));
		assertTrue(read.getTimingRace().get(0).isSetTimingMethod());
		assertEquals(TimingMethod.SPLIT_FINISH, read.getTimingRace().get(0).getTimingMethod());
		assertFalse(read.getTimingRace().get(1).isSetTimingMethod());
		assertEquals(List.of("Race \"Unspecified\" (R2) has no timing method; TDI requires one for every race."),
				TdiValidation.errors(read));
		Crossing crossing = read.getTimingStation().get(0).getCrossing().get(0);
		assertEquals(0L, crossing.getTimeCapture().getTime());
		assertEquals(0, crossing.getIdentification().getIdentifier().getId());
	}

	@Test
	void timingMethodIsTheOnlyRequiredAttributeWithoutADefault() {
		for (EClassifier classifier : TimingDataInterchangePackage.eINSTANCE.getEClassifiers()) {
			if (!(classifier instanceof EClass eClass)) {
				continue;
			}
			for (EStructuralFeature feature : eClass.getEStructuralFeatures()) {
				if (feature instanceof EAttribute attribute && attribute.isRequired()
						&& attribute.getDefaultValueLiteral() == null) {
					assertEquals(TimingDataInterchangePackage.Literals.TIMING_RACE__TIMING_METHOD, attribute);
				}
			}
		}
	}

	private static int count(String text, String part) {
		return text.split(java.util.regex.Pattern.quote(part), -1).length - 1;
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
		TdiXmi.save(resource, out);
		return out.toString(StandardCharsets.UTF_8);
	}

	private static TimingRegatta load(String xmi) throws IOException {
		Resource resource = resourceSet().createResource(URI.createURI("memory:/in.tdi"));
		resource.load(new ByteArrayInputStream(xmi.getBytes(StandardCharsets.UTF_8)), Map.of());
		return (TimingRegatta) resource.getContents().get(0);
	}
}
