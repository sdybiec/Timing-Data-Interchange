/**
 */
package org.rowtown.rms.tdi.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import org.rowtown.rms.tdi.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage
 * @generated
 */
public class TimingDataInterchangeSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static TimingDataInterchangePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimingDataInterchangeSwitch() {
		if (modelPackage == null) {
			modelPackage = TimingDataInterchangePackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case TimingDataInterchangePackage.TIMING_REGATTA: {
				TimingRegatta timingRegatta = (TimingRegatta)theEObject;
				T result = caseTimingRegatta(timingRegatta);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMING_STATION: {
				TimingStation timingStation = (TimingStation)theEObject;
				T result = caseTimingStation(timingStation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMING_RACE: {
				TimingRace timingRace = (TimingRace)theEObject;
				T result = caseTimingRace(timingRace);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMING_RACING_CREW: {
				TimingRacingCrew timingRacingCrew = (TimingRacingCrew)theEObject;
				T result = caseTimingRacingCrew(timingRacingCrew);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.CROSSING: {
				Crossing crossing = (Crossing)theEObject;
				T result = caseCrossing(crossing);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.CREW_IDENTIFIER: {
				CrewIdentifier crewIdentifier = (CrewIdentifier)theEObject;
				T result = caseCrewIdentifier(crewIdentifier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER: {
				RaceCrewIdentifier raceCrewIdentifier = (RaceCrewIdentifier)theEObject;
				T result = caseRaceCrewIdentifier(raceCrewIdentifier);
				if (result == null) result = caseCrewIdentifier(raceCrewIdentifier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER: {
				RegattaCrewIdentifier regattaCrewIdentifier = (RegattaCrewIdentifier)theEObject;
				T result = caseRegattaCrewIdentifier(regattaCrewIdentifier);
				if (result == null) result = caseCrewIdentifier(regattaCrewIdentifier);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.OBSERVATION: {
				Observation observation = (Observation)theEObject;
				T result = caseObservation(observation);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIME_CAPTURE: {
				TimeCapture timeCapture = (TimeCapture)theEObject;
				T result = caseTimeCapture(timeCapture);
				if (result == null) result = caseObservation(timeCapture);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.CREW_IDENTIFICATION: {
				CrewIdentification crewIdentification = (CrewIdentification)theEObject;
				T result = caseCrewIdentification(crewIdentification);
				if (result == null) result = caseObservation(crewIdentification);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.REGATTA_KEY: {
				RegattaKey regattaKey = (RegattaKey)theEObject;
				T result = caseRegattaKey(regattaKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.RACE_COURSE_KEY: {
				RaceCourseKey raceCourseKey = (RaceCourseKey)theEObject;
				T result = caseRaceCourseKey(raceCourseKey);
				if (result == null) result = caseRegattaKey(raceCourseKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY: {
				TimingMilestoneKey timingMilestoneKey = (TimingMilestoneKey)theEObject;
				T result = caseTimingMilestoneKey(timingMilestoneKey);
				if (result == null) result = caseRaceCourseKey(timingMilestoneKey);
				if (result == null) result = caseRegattaKey(timingMilestoneKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMING_STATION_KEY: {
				TimingStationKey timingStationKey = (TimingStationKey)theEObject;
				T result = caseTimingStationKey(timingStationKey);
				if (result == null) result = caseTimingMilestoneKey(timingStationKey);
				if (result == null) result = caseRaceCourseKey(timingStationKey);
				if (result == null) result = caseRegattaKey(timingStationKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMED_RACE_KEY: {
				TimedRaceKey timedRaceKey = (TimedRaceKey)theEObject;
				T result = caseTimedRaceKey(timedRaceKey);
				if (result == null) result = caseRegattaKey(timedRaceKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY: {
				TimedRacingCrewKey timedRacingCrewKey = (TimedRacingCrewKey)theEObject;
				T result = caseTimedRacingCrewKey(timedRacingCrewKey);
				if (result == null) result = caseTimedRaceKey(timedRacingCrewKey);
				if (result == null) result = caseRegattaKey(timedRacingCrewKey);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.RESULTS_EXCEPTION: {
				ResultsException resultsException = (ResultsException)theEObject;
				T result = caseResultsException(resultsException);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case TimingDataInterchangePackage.PENALTY_ASSESSMENT: {
				PenaltyAssessment penaltyAssessment = (PenaltyAssessment)theEObject;
				T result = casePenaltyAssessment(penaltyAssessment);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Regatta</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Regatta</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingRegatta(TimingRegatta object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Station</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Station</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingStation(TimingStation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Race</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Race</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingRace(TimingRace object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Racing Crew</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Racing Crew</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingRacingCrew(TimingRacingCrew object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Crossing</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Crossing</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCrossing(Crossing object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Crew Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Crew Identifier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCrewIdentifier(CrewIdentifier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Race Crew Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Race Crew Identifier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRaceCrewIdentifier(RaceCrewIdentifier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Regatta Crew Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Regatta Crew Identifier</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRegattaCrewIdentifier(RegattaCrewIdentifier object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Observation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Observation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseObservation(Observation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Time Capture</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Time Capture</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimeCapture(TimeCapture object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Crew Identification</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Crew Identification</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCrewIdentification(CrewIdentification object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Regatta Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Regatta Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRegattaKey(RegattaKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Race Course Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Race Course Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRaceCourseKey(RaceCourseKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Milestone Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Milestone Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingMilestoneKey(TimingMilestoneKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timing Station Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timing Station Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimingStationKey(TimingStationKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timed Race Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timed Race Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimedRaceKey(TimedRaceKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Timed Racing Crew Key</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Timed Racing Crew Key</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimedRacingCrewKey(TimedRacingCrewKey object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Results Exception</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Results Exception</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseResultsException(ResultsException object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Penalty Assessment</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Penalty Assessment</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePenaltyAssessment(PenaltyAssessment object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //TimingDataInterchangeSwitch
