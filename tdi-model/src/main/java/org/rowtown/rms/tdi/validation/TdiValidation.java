package org.rowtown.rms.tdi.validation;

import java.util.ArrayList;
import java.util.List;

import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRegatta;

/**
 * Checks a TDI document for what the metamodel requires but EMF's defaults would hide.
 *
 * <p>A race's timing method is required: a document with a race whose {@code timingMethod} is not set is not valid
 * TDI. The attribute is unsettable, so "not specified" is {@code !isSetTimingMethod()}; a race set to
 * {@code splitFinish}, the enum's first literal, is set and valid. A reader must not guess a method for an
 * unspecified race.
 */
public final class TdiValidation {

	private TdiValidation() {
	}

	/** The races of {@code regatta} whose timing method is not specified, in document order. */
	public static List<TimingRace> racesWithoutTimingMethod(TimingRegatta regatta) {
		List<TimingRace> missing = new ArrayList<>();
		if (regatta == null) {
			return missing;
		}
		for (TimingRace race : regatta.getTimingRace()) {
			if (!race.isSetTimingMethod()) {
				missing.add(race);
			}
		}
		return missing;
	}

	/** One error message per race of {@code regatta} without a timing method; empty when there is none. */
	public static List<String> errors(TimingRegatta regatta) {
		List<String> errors = new ArrayList<>();
		for (TimingRace race : racesWithoutTimingMethod(regatta)) {
			errors.add("Race " + describe(race) + " has no timing method; TDI requires one for every race.");
		}
		return errors;
	}

	/**
	 * Throws when {@code regatta} is not valid TDI because a race has no timing method, naming every such race.
	 *
	 * @throws InvalidTdiException naming the races without a timing method
	 */
	public static void requireTimingMethods(TimingRegatta regatta) {
		List<TimingRace> missing = racesWithoutTimingMethod(regatta);
		if (!missing.isEmpty()) {
			throw new InvalidTdiException(missing);
		}
	}

	/** A race as a person would recognise it: its name, else its event/stage/race keys, else its number or id. */
	public static String describe(TimingRace race) {
		StringBuilder text = new StringBuilder();
		if (race.getName() != null && !race.getName().isBlank()) {
			text.append('"').append(race.getName()).append('"');
		}
		String keys = join(race.getEventId(), race.getStageId(), race.getRaceId());
		if (!keys.isEmpty()) {
			text.append(text.length() == 0 ? keys : " (" + keys + ")");
		}
		if (text.length() == 0 && race.getRaceNumber() != null && !race.getRaceNumber().isBlank()) {
			text.append("number ").append(race.getRaceNumber());
		}
		if (text.length() == 0 && race.getId() != null && !race.getId().isBlank()) {
			text.append("id ").append(race.getId());
		}
		return text.length() == 0 ? "(unnamed)" : text.toString();
	}

	private static String join(String... parts) {
		StringBuilder text = new StringBuilder();
		for (String part : parts) {
			if (part != null && !part.isBlank()) {
				if (text.length() > 0) {
					text.append('/');
				}
				text.append(part);
			}
		}
		return text.toString();
	}

	/** A TDI document that is not valid because one or more races have no timing method. */
	public static final class InvalidTdiException extends IllegalArgumentException {

		private static final long serialVersionUID = 1L;

		private final transient List<TimingRace> races;

		public InvalidTdiException(List<TimingRace> races) {
			super(message(races));
			this.races = List.copyOf(races);
		}

		/** The races without a timing method. */
		public List<TimingRace> races() {
			return races;
		}

		private static String message(List<TimingRace> races) {
			StringBuilder text = new StringBuilder("Not valid TDI: ");
			text.append(races.size() == 1 ? "a race has" : races.size() + " races have");
			text.append(" no timing method: ");
			for (int i = 0; i < races.size(); i++) {
				if (i > 0) {
					text.append(", ");
				}
				text.append(describe(races.get(i)));
			}
			return text.toString();
		}
	}
}
