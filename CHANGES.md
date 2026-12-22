# Changes

## 2.0.0

A breaking change for the timing clients (TimingPad, the laptop timing tool, the Sprint Race Timer) and Results
Manager, so that TDI documents can be shared and synchronized through Vellum. The namespace URI is unchanged.

- **Containment.** `Crossing.identification`, `Crossing.timeCapture`, `CrewIdentification.identifier`,
  `RaceCrewIdentifier.raceKey` and `RegattaCrewIdentifier.regattaKey` are now containments. Before, a crossing only
  pointed at its identification and time capture, so they had to live somewhere else in the resource, and Vellum
  does not record objects nothing contains. A crossing now owns them.
- **`TimeContent.elapsed`** (value 2): an elapsed time from the start. The Sprint Race Timer records the winner's
  time as an elapsed-time crossing; the other crews' times stay split intervals.
- **Stable ids.** `TimingStation.id` and `TimingRace.id`, set when the start list is published, so a station or race
  is found again after a reinstall or a rename.
- **A race's timing method is required.** `TimingRace.timingMethod` is now `unsettable` with `lowerBound="1"`. A
  document with a race whose timing method is not set is not valid TDI: a reader must reject it rather than guess a
  method. Being unsettable, the attribute is set even at `splitFinish`, the enum's first literal, so XMI writes
  `timingMethod="splitFinish"` and Vellum carries it, while an unspecified method is absent (`isSetTimingMethod()` is
  false). The enum's literals and values are unchanged. `org.rowtown.rms.tdi.validation.TdiValidation` lists the races
  without a timing method, with messages naming them, and `requireTimingMethods` throws for them; EMF's
  `Diagnostician` reports the same races as missing a required feature. Writers must set the method on every race.
- **Defaults spelled out, and written.** Attributes whose default is a real value writers produce now state it
  (`defaultValueLiteral`): `TimingStation.versionId` (`Primary`), `position` (`start`) and `progressDistance`
  (`0.0`); `TimingRacingCrew.eligibilityStatus` (`eligible`); `Crossing.captureStatus` (`expected`) and
  `publishStatus` (`unpublished`); `CrewIdentifier.id` (`0`, a sprint start's lane); `TimeCapture.time` (`0`, a
  sprint winner's interval) and `timeContent` (`timeOfDay`); `TimingStationKey.versionId` (`Primary`);
  `TimedRacingCrewKey.laneOrBowNumber` (`0`); `PenaltyAssessment.assessment` (`0`). Each is the value EMF already
  read for an unset attribute, so nothing reads differently. `org.rowtown.rms.tdi.io.TdiXmi.saveOptions()` is how
  every Java writer saves a TDI file: with `XMLResource.OPTION_KEEP_DEFAULT_CONTENT`, which writes those attributes
  even at their default, so a file shows them. `timingMethod` has no default and is written only when set. Files grow
  by those attributes. Vellum's wire form is unchanged: it carries what is set, as before.
- **Ecore types.** The XMLType data types (`String`, `Long`, `Int`) are replaced by Ecore's `EString`, `ELong` and
  `EInt`, which every EMF runtime (including Sapwood in the browser) understands.
- **`LocalDate` and `LocalTime`** convert to and from their ISO text (`parse` / `toString`).
- **Operation bodies** for `RaceCrewIdentifier.resolveRacingCrew`, `RegattaKey.isFullySpecified`, `getId` and
  `toRegattaNameString`, which were empty.
- The genmodel's stale settings for `TimingRacingCrew.penalty` (shown as a child though it is a reference) are fixed.

Documents written with 1.0.0 have not been checked against 2.0.0; treat them as needing conversion.
