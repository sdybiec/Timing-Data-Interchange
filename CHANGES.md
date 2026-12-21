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
- **Ecore types.** The XMLType data types (`String`, `Long`, `Int`) are replaced by Ecore's `EString`, `ELong` and
  `EInt`, which every EMF runtime (including Sapwood in the browser) understands.
- **`LocalDate` and `LocalTime`** convert to and from their ISO text (`parse` / `toString`).
- **Operation bodies** for `RaceCrewIdentifier.resolveRacingCrew`, `RegattaKey.isFullySpecified`, `getId` and
  `toRegattaNameString`, which were empty.
- The genmodel's stale settings for `TimingRacingCrew.penalty` (shown as a child though it is a reference) are fixed.

Documents written with 1.0.0 keep loading where a crossing's identification and time capture were serialized
inside it; documents that kept them elsewhere in the resource need converting.
