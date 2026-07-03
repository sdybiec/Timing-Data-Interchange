/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage
 * @generated
 */
public interface TimingDataInterchangeFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	TimingDataInterchangeFactory eINSTANCE = org.rowtown.rms.tdi.impl.TimingDataInterchangeFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Timing Regatta</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Regatta</em>'.
	 * @generated
	 */
	TimingRegatta createTimingRegatta();

	/**
	 * Returns a new object of class '<em>Timing Station</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Station</em>'.
	 * @generated
	 */
	TimingStation createTimingStation();

	/**
	 * Returns a new object of class '<em>Timing Race</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Race</em>'.
	 * @generated
	 */
	TimingRace createTimingRace();

	/**
	 * Returns a new object of class '<em>Timing Racing Crew</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Racing Crew</em>'.
	 * @generated
	 */
	TimingRacingCrew createTimingRacingCrew();

	/**
	 * Returns a new object of class '<em>Crossing</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Crossing</em>'.
	 * @generated
	 */
	Crossing createCrossing();

	/**
	 * Returns a new object of class '<em>Race Crew Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Race Crew Identifier</em>'.
	 * @generated
	 */
	RaceCrewIdentifier createRaceCrewIdentifier();

	/**
	 * Returns a new object of class '<em>Regatta Crew Identifier</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Regatta Crew Identifier</em>'.
	 * @generated
	 */
	RegattaCrewIdentifier createRegattaCrewIdentifier();

	/**
	 * Returns a new object of class '<em>Time Capture</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Time Capture</em>'.
	 * @generated
	 */
	TimeCapture createTimeCapture();

	/**
	 * Returns a new object of class '<em>Crew Identification</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Crew Identification</em>'.
	 * @generated
	 */
	CrewIdentification createCrewIdentification();

	/**
	 * Returns a new object of class '<em>Regatta Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Regatta Key</em>'.
	 * @generated
	 */
	RegattaKey createRegattaKey();

	/**
	 * Returns a new object of class '<em>Race Course Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Race Course Key</em>'.
	 * @generated
	 */
	RaceCourseKey createRaceCourseKey();

	/**
	 * Returns a new object of class '<em>Timing Milestone Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Milestone Key</em>'.
	 * @generated
	 */
	TimingMilestoneKey createTimingMilestoneKey();

	/**
	 * Returns a new object of class '<em>Timing Station Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timing Station Key</em>'.
	 * @generated
	 */
	TimingStationKey createTimingStationKey();

	/**
	 * Returns a new object of class '<em>Timed Race Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timed Race Key</em>'.
	 * @generated
	 */
	TimedRaceKey createTimedRaceKey();

	/**
	 * Returns a new object of class '<em>Timed Racing Crew Key</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Timed Racing Crew Key</em>'.
	 * @generated
	 */
	TimedRacingCrewKey createTimedRacingCrewKey();

	/**
	 * Returns a new object of class '<em>Results Exception</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Results Exception</em>'.
	 * @generated
	 */
	ResultsException createResultsException();

	/**
	 * Returns a new object of class '<em>Penalty Assessment</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Penalty Assessment</em>'.
	 * @generated
	 */
	PenaltyAssessment createPenaltyAssessment();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	TimingDataInterchangePackage getTimingDataInterchangePackage();

} //TimingDataInterchangeFactory
