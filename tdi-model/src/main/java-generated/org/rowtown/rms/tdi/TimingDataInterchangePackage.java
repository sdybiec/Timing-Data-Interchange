/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangeFactory
 * @model kind="package"
 * @generated
 */
public interface TimingDataInterchangePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "tdi";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.rowtown.org/TDI/1.0.0";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "tdi";

	/**
	 * The package content type ID.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eCONTENT_TYPE = "tdi";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	TimingDataInterchangePackage eINSTANCE = org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl.init();

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl <em>Timing Regatta</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingRegattaImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRegatta()
	 * @generated
	 */
	int TIMING_REGATTA = 0;

	/**
	 * The feature id for the '<em><b>Timing Station</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__TIMING_STATION = 0;

	/**
	 * The feature id for the '<em><b>Timing Race</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__TIMING_RACE = 1;

	/**
	 * The feature id for the '<em><b>Penalty</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__PENALTY = 2;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__REGATTA_ID = 3;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__DAY = 4;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__MONTH = 5;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__YEAR = 6;

	/**
	 * The feature id for the '<em><b>Short Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA__SHORT_NAME = 7;

	/**
	 * The number of structural features of the '<em>Timing Regatta</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Timing Regatta</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_REGATTA_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingStationImpl <em>Timing Station</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingStationImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStation()
	 * @generated
	 */
	int TIMING_STATION = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__ID = 0;

	/**
	 * The feature id for the '<em><b>Crossing</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__CROSSING = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__NAME = 2;

	/**
	 * The feature id for the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__RACE_COURSE_ID = 3;

	/**
	 * The feature id for the '<em><b>Milestone Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__MILESTONE_ID = 4;

	/**
	 * The feature id for the '<em><b>Version Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__VERSION_ID = 5;

	/**
	 * The feature id for the '<em><b>Position</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__POSITION = 6;

	/**
	 * The feature id for the '<em><b>Progress Distance</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__PROGRESS_DISTANCE = 7;

	/**
	 * The feature id for the '<em><b>Timing Regatta</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION__TIMING_REGATTA = 8;

	/**
	 * The number of structural features of the '<em>Timing Station</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_FEATURE_COUNT = 9;

	/**
	 * The number of operations of the '<em>Timing Station</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingRaceImpl <em>Timing Race</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingRaceImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRace()
	 * @generated
	 */
	int TIMING_RACE = 2;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__ID = 0;

	/**
	 * The feature id for the '<em><b>Timing Racing Crew</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__TIMING_RACING_CREW = 1;

	/**
	 * The feature id for the '<em><b>Event Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__EVENT_ID = 2;

	/**
	 * The feature id for the '<em><b>Stage Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__STAGE_ID = 3;

	/**
	 * The feature id for the '<em><b>Race Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__RACE_ID = 4;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__NAME = 5;

	/**
	 * The feature id for the '<em><b>Race Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__RACE_NUMBER = 6;

	/**
	 * The feature id for the '<em><b>Progression Rule</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__PROGRESSION_RULE = 7;

	/**
	 * The feature id for the '<em><b>Winning Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__WINNING_TIME = 8;

	/**
	 * The feature id for the '<em><b>Timing Method</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__TIMING_METHOD = 9;

	/**
	 * The feature id for the '<em><b>Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__STATUS = 10;

	/**
	 * The feature id for the '<em><b>Shell Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__SHELL_TYPE = 11;

	/**
	 * The feature id for the '<em><b>Scheduled Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__SCHEDULED_DATE = 12;

	/**
	 * The feature id for the '<em><b>Scheduled Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__SCHEDULED_TIME = 13;

	/**
	 * The feature id for the '<em><b>Timing Regatta</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE__TIMING_REGATTA = 14;

	/**
	 * The number of structural features of the '<em>Timing Race</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE_FEATURE_COUNT = 15;

	/**
	 * The number of operations of the '<em>Timing Race</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl <em>Timing Racing Crew</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingRacingCrewImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRacingCrew()
	 * @generated
	 */
	int TIMING_RACING_CREW = 3;

	/**
	 * The feature id for the '<em><b>Exception</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__EXCEPTION = 0;

	/**
	 * The feature id for the '<em><b>Bow Or Lane Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__BOW_OR_LANE_NUMBER = 1;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__NAME = 2;

	/**
	 * The feature id for the '<em><b>Status Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__STATUS_ID = 3;

	/**
	 * The feature id for the '<em><b>Stroke Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__STROKE_NAME = 4;

	/**
	 * The feature id for the '<em><b>Timing Race</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__TIMING_RACE = 5;

	/**
	 * The feature id for the '<em><b>Comments</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__COMMENTS = 6;

	/**
	 * The feature id for the '<em><b>Timing Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__TIMING_STATUS = 7;

	/**
	 * The feature id for the '<em><b>Eligibility Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__ELIGIBILITY_STATUS = 8;

	/**
	 * The feature id for the '<em><b>Crossing</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__CROSSING = 9;

	/**
	 * The feature id for the '<em><b>Penalty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW__PENALTY = 10;

	/**
	 * The number of structural features of the '<em>Timing Racing Crew</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW_FEATURE_COUNT = 11;

	/**
	 * The number of operations of the '<em>Timing Racing Crew</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_RACING_CREW_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.CrossingImpl <em>Crossing</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.CrossingImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrossing()
	 * @generated
	 */
	int CROSSING = 4;

	/**
	 * The feature id for the '<em><b>Identification</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__IDENTIFICATION = 0;

	/**
	 * The feature id for the '<em><b>Time Capture</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__TIME_CAPTURE = 1;

	/**
	 * The feature id for the '<em><b>Capture Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__CAPTURE_STATUS = 2;

	/**
	 * The feature id for the '<em><b>Publish Status</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__PUBLISH_STATUS = 3;

	/**
	 * The feature id for the '<em><b>Last Modified Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__LAST_MODIFIED_DATE = 4;

	/**
	 * The feature id for the '<em><b>Last Modified Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING__LAST_MODIFIED_TIME = 5;

	/**
	 * The number of structural features of the '<em>Crossing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING_FEATURE_COUNT = 6;

	/**
	 * The number of operations of the '<em>Crossing</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CROSSING_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.CrewIdentifierImpl <em>Crew Identifier</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.CrewIdentifierImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrewIdentifier()
	 * @generated
	 */
	int CREW_IDENTIFIER = 5;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFIER__ID = 0;

	/**
	 * The number of structural features of the '<em>Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFIER_FEATURE_COUNT = 1;

	/**
	 * The operation id for the '<em>Resolve Racing Crew</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFIER___RESOLVE_RACING_CREW = 0;

	/**
	 * The number of operations of the '<em>Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFIER_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.RaceCrewIdentifierImpl <em>Race Crew Identifier</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.RaceCrewIdentifierImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceCrewIdentifier()
	 * @generated
	 */
	int RACE_CREW_IDENTIFIER = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_CREW_IDENTIFIER__ID = CREW_IDENTIFIER__ID;

	/**
	 * The feature id for the '<em><b>Race Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_CREW_IDENTIFIER__RACE_KEY = CREW_IDENTIFIER_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Race Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_CREW_IDENTIFIER_FEATURE_COUNT = CREW_IDENTIFIER_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Resolve Racing Crew</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_CREW_IDENTIFIER___RESOLVE_RACING_CREW = CREW_IDENTIFIER___RESOLVE_RACING_CREW;

	/**
	 * The number of operations of the '<em>Race Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_CREW_IDENTIFIER_OPERATION_COUNT = CREW_IDENTIFIER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.RegattaCrewIdentifierImpl <em>Regatta Crew Identifier</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.RegattaCrewIdentifierImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRegattaCrewIdentifier()
	 * @generated
	 */
	int REGATTA_CREW_IDENTIFIER = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_CREW_IDENTIFIER__ID = CREW_IDENTIFIER__ID;

	/**
	 * The feature id for the '<em><b>Regatta Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_CREW_IDENTIFIER__REGATTA_KEY = CREW_IDENTIFIER_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Regatta Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_CREW_IDENTIFIER_FEATURE_COUNT = CREW_IDENTIFIER_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Resolve Racing Crew</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_CREW_IDENTIFIER___RESOLVE_RACING_CREW = CREW_IDENTIFIER___RESOLVE_RACING_CREW;

	/**
	 * The number of operations of the '<em>Regatta Crew Identifier</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_CREW_IDENTIFIER_OPERATION_COUNT = CREW_IDENTIFIER_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.ObservationImpl <em>Observation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.ObservationImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getObservation()
	 * @generated
	 */
	int OBSERVATION = 8;

	/**
	 * The feature id for the '<em><b>Created</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION__CREATED = 0;

	/**
	 * The feature id for the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION__COMMENT = 1;

	/**
	 * The number of structural features of the '<em>Observation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Observation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSERVATION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimeCaptureImpl <em>Time Capture</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimeCaptureImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimeCapture()
	 * @generated
	 */
	int TIME_CAPTURE = 9;

	/**
	 * The feature id for the '<em><b>Created</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE__CREATED = OBSERVATION__CREATED;

	/**
	 * The feature id for the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE__COMMENT = OBSERVATION__COMMENT;

	/**
	 * The feature id for the '<em><b>Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE__TIME = OBSERVATION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Time Content</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE__TIME_CONTENT = OBSERVATION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Time Capture</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE_FEATURE_COUNT = OBSERVATION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Time Capture</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_CAPTURE_OPERATION_COUNT = OBSERVATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.CrewIdentificationImpl <em>Crew Identification</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.CrewIdentificationImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrewIdentification()
	 * @generated
	 */
	int CREW_IDENTIFICATION = 10;

	/**
	 * The feature id for the '<em><b>Created</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFICATION__CREATED = OBSERVATION__CREATED;

	/**
	 * The feature id for the '<em><b>Comment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFICATION__COMMENT = OBSERVATION__COMMENT;

	/**
	 * The feature id for the '<em><b>Identifier</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFICATION__IDENTIFIER = OBSERVATION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Crew Identification</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFICATION_FEATURE_COUNT = OBSERVATION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Crew Identification</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CREW_IDENTIFICATION_OPERATION_COUNT = OBSERVATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.RegattaKeyImpl <em>Regatta Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.RegattaKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRegattaKey()
	 * @generated
	 */
	int REGATTA_KEY = 11;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY__REGATTA_ID = 0;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY__YEAR = 1;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY__MONTH = 2;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY__DAY = 3;

	/**
	 * The number of structural features of the '<em>Regatta Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY_FEATURE_COUNT = 4;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY___IS_FULLY_SPECIFIED = 0;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY___GET_ID = 1;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY___TO_REGATTA_NAME_STRING = 2;

	/**
	 * The number of operations of the '<em>Regatta Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REGATTA_KEY_OPERATION_COUNT = 3;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.RaceCourseKeyImpl <em>Race Course Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.RaceCourseKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceCourseKey()
	 * @generated
	 */
	int RACE_COURSE_KEY = 12;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY__REGATTA_ID = REGATTA_KEY__REGATTA_ID;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY__YEAR = REGATTA_KEY__YEAR;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY__MONTH = REGATTA_KEY__MONTH;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY__DAY = REGATTA_KEY__DAY;

	/**
	 * The feature id for the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY__RACE_COURSE_ID = REGATTA_KEY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Race Course Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY_FEATURE_COUNT = REGATTA_KEY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY___IS_FULLY_SPECIFIED = REGATTA_KEY___IS_FULLY_SPECIFIED;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY___GET_ID = REGATTA_KEY___GET_ID;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY___TO_REGATTA_NAME_STRING = REGATTA_KEY___TO_REGATTA_NAME_STRING;

	/**
	 * The number of operations of the '<em>Race Course Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RACE_COURSE_KEY_OPERATION_COUNT = REGATTA_KEY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingMilestoneKeyImpl <em>Timing Milestone Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingMilestoneKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingMilestoneKey()
	 * @generated
	 */
	int TIMING_MILESTONE_KEY = 13;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__REGATTA_ID = RACE_COURSE_KEY__REGATTA_ID;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__YEAR = RACE_COURSE_KEY__YEAR;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__MONTH = RACE_COURSE_KEY__MONTH;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__DAY = RACE_COURSE_KEY__DAY;

	/**
	 * The feature id for the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__RACE_COURSE_ID = RACE_COURSE_KEY__RACE_COURSE_ID;

	/**
	 * The feature id for the '<em><b>Milestone Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY__MILESTONE_ID = RACE_COURSE_KEY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Timing Milestone Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY_FEATURE_COUNT = RACE_COURSE_KEY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY___IS_FULLY_SPECIFIED = RACE_COURSE_KEY___IS_FULLY_SPECIFIED;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY___GET_ID = RACE_COURSE_KEY___GET_ID;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY___TO_REGATTA_NAME_STRING = RACE_COURSE_KEY___TO_REGATTA_NAME_STRING;

	/**
	 * The number of operations of the '<em>Timing Milestone Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_MILESTONE_KEY_OPERATION_COUNT = RACE_COURSE_KEY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimingStationKeyImpl <em>Timing Station Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimingStationKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStationKey()
	 * @generated
	 */
	int TIMING_STATION_KEY = 14;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__REGATTA_ID = TIMING_MILESTONE_KEY__REGATTA_ID;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__YEAR = TIMING_MILESTONE_KEY__YEAR;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__MONTH = TIMING_MILESTONE_KEY__MONTH;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__DAY = TIMING_MILESTONE_KEY__DAY;

	/**
	 * The feature id for the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__RACE_COURSE_ID = TIMING_MILESTONE_KEY__RACE_COURSE_ID;

	/**
	 * The feature id for the '<em><b>Milestone Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__MILESTONE_ID = TIMING_MILESTONE_KEY__MILESTONE_ID;

	/**
	 * The feature id for the '<em><b>Version Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY__VERSION_ID = TIMING_MILESTONE_KEY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Timing Station Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY_FEATURE_COUNT = TIMING_MILESTONE_KEY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY___IS_FULLY_SPECIFIED = TIMING_MILESTONE_KEY___IS_FULLY_SPECIFIED;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY___GET_ID = TIMING_MILESTONE_KEY___GET_ID;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY___TO_REGATTA_NAME_STRING = TIMING_MILESTONE_KEY___TO_REGATTA_NAME_STRING;

	/**
	 * The number of operations of the '<em>Timing Station Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMING_STATION_KEY_OPERATION_COUNT = TIMING_MILESTONE_KEY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimedRaceKeyImpl <em>Timed Race Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimedRaceKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimedRaceKey()
	 * @generated
	 */
	int TIMED_RACE_KEY = 15;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__REGATTA_ID = REGATTA_KEY__REGATTA_ID;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__YEAR = REGATTA_KEY__YEAR;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__MONTH = REGATTA_KEY__MONTH;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__DAY = REGATTA_KEY__DAY;

	/**
	 * The feature id for the '<em><b>Event Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__EVENT_ID = REGATTA_KEY_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Stage Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__STAGE_ID = REGATTA_KEY_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Race Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY__RACE_ID = REGATTA_KEY_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Timed Race Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY_FEATURE_COUNT = REGATTA_KEY_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY___IS_FULLY_SPECIFIED = REGATTA_KEY___IS_FULLY_SPECIFIED;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY___GET_ID = REGATTA_KEY___GET_ID;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY___TO_REGATTA_NAME_STRING = REGATTA_KEY___TO_REGATTA_NAME_STRING;

	/**
	 * The number of operations of the '<em>Timed Race Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACE_KEY_OPERATION_COUNT = REGATTA_KEY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.TimedRacingCrewKeyImpl <em>Timed Racing Crew Key</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.TimedRacingCrewKeyImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimedRacingCrewKey()
	 * @generated
	 */
	int TIMED_RACING_CREW_KEY = 16;

	/**
	 * The feature id for the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__REGATTA_ID = TIMED_RACE_KEY__REGATTA_ID;

	/**
	 * The feature id for the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__YEAR = TIMED_RACE_KEY__YEAR;

	/**
	 * The feature id for the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__MONTH = TIMED_RACE_KEY__MONTH;

	/**
	 * The feature id for the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__DAY = TIMED_RACE_KEY__DAY;

	/**
	 * The feature id for the '<em><b>Event Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__EVENT_ID = TIMED_RACE_KEY__EVENT_ID;

	/**
	 * The feature id for the '<em><b>Stage Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__STAGE_ID = TIMED_RACE_KEY__STAGE_ID;

	/**
	 * The feature id for the '<em><b>Race Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__RACE_ID = TIMED_RACE_KEY__RACE_ID;

	/**
	 * The feature id for the '<em><b>Lane Or Bow Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER = TIMED_RACE_KEY_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Timed Racing Crew Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY_FEATURE_COUNT = TIMED_RACE_KEY_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Is Fully Specified</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY___IS_FULLY_SPECIFIED = TIMED_RACE_KEY___IS_FULLY_SPECIFIED;

	/**
	 * The operation id for the '<em>Get Id</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY___GET_ID = TIMED_RACE_KEY___GET_ID;

	/**
	 * The operation id for the '<em>To Regatta Name String</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY___TO_REGATTA_NAME_STRING = TIMED_RACE_KEY___TO_REGATTA_NAME_STRING;

	/**
	 * The number of operations of the '<em>Timed Racing Crew Key</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIMED_RACING_CREW_KEY_OPERATION_COUNT = TIMED_RACE_KEY_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.ResultsExceptionImpl <em>Results Exception</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.ResultsExceptionImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getResultsException()
	 * @generated
	 */
	int RESULTS_EXCEPTION = 17;

	/**
	 * The feature id for the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTS_EXCEPTION__MESSAGE = 0;

	/**
	 * The feature id for the '<em><b>Severity</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTS_EXCEPTION__SEVERITY = 1;

	/**
	 * The feature id for the '<em><b>Timed Racing Crew</b></em>' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTS_EXCEPTION__TIMED_RACING_CREW = 2;

	/**
	 * The number of structural features of the '<em>Results Exception</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTS_EXCEPTION_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Results Exception</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTS_EXCEPTION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.impl.PenaltyAssessmentImpl <em>Penalty Assessment</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.impl.PenaltyAssessmentImpl
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPenaltyAssessment()
	 * @generated
	 */
	int PENALTY_ASSESSMENT = 18;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT__TYPE = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT__NAME = 1;

	/**
	 * The feature id for the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT__CODE = 2;

	/**
	 * The feature id for the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT__DESCRIPTION = 3;

	/**
	 * The feature id for the '<em><b>Assessment</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT__ASSESSMENT = 4;

	/**
	 * The number of structural features of the '<em>Penalty Assessment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Penalty Assessment</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PENALTY_ASSESSMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.ResultsVersion <em>Results Version</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getResultsVersion()
	 * @generated
	 */
	int RESULTS_VERSION = 19;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.MilestonePosition <em>Milestone Position</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.MilestonePosition
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getMilestonePosition()
	 * @generated
	 */
	int MILESTONE_POSITION = 20;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.TimeContent <em>Time Content</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.TimeContent
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimeContent()
	 * @generated
	 */
	int TIME_CONTENT = 21;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.CaptureStatus <em>Capture Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.CaptureStatus
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCaptureStatus()
	 * @generated
	 */
	int CAPTURE_STATUS = 22;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.PublishStatus <em>Publish Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.PublishStatus
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPublishStatus()
	 * @generated
	 */
	int PUBLISH_STATUS = 23;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.RaceStatus <em>Race Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.RaceStatus
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceStatus()
	 * @generated
	 */
	int RACE_STATUS = 24;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.EligibilityStatus <em>Eligibility Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.EligibilityStatus
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getEligibilityStatus()
	 * @generated
	 */
	int ELIGIBILITY_STATUS = 25;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.TimingStatus <em>Timing Status</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.TimingStatus
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStatus()
	 * @generated
	 */
	int TIMING_STATUS = 26;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.ShellType <em>Shell Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.ShellType
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getShellType()
	 * @generated
	 */
	int SHELL_TYPE = 27;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.TimingMethod <em>Timing Method</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.TimingMethod
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingMethod()
	 * @generated
	 */
	int TIMING_METHOD = 28;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.Severity <em>Severity</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.Severity
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getSeverity()
	 * @generated
	 */
	int SEVERITY = 29;

	/**
	 * The meta object id for the '{@link org.rowtown.rms.tdi.PenaltyType <em>Penalty Type</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.rowtown.rms.tdi.PenaltyType
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPenaltyType()
	 * @generated
	 */
	int PENALTY_TYPE = 30;

	/**
	 * The meta object id for the '<em>Local Date</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.time.LocalDate
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getLocalDate()
	 * @generated
	 */
	int LOCAL_DATE = 31;

	/**
	 * The meta object id for the '<em>Local Time</em>' data type.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see java.time.LocalTime
	 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getLocalTime()
	 * @generated
	 */
	int LOCAL_TIME = 32;


	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Regatta</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta
	 * @generated
	 */
	EClass getTimingRegatta();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingRegatta#getTimingStation <em>Timing Station</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Timing Station</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getTimingStation()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EReference getTimingRegatta_TimingStation();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingRegatta#getTimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Timing Race</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getTimingRace()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EReference getTimingRegatta_TimingRace();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingRegatta#getPenalty <em>Penalty</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Penalty</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getPenalty()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EReference getTimingRegatta_Penalty();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRegatta#getRegattaId <em>Regatta Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Regatta Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getRegattaId()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EAttribute getTimingRegatta_RegattaId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRegatta#getDay <em>Day</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Day</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getDay()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EAttribute getTimingRegatta_Day();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRegatta#getMonth <em>Month</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Month</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getMonth()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EAttribute getTimingRegatta_Month();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRegatta#getYear <em>Year</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Year</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getYear()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EAttribute getTimingRegatta_Year();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRegatta#getShortName <em>Short Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Short Name</em>'.
	 * @see org.rowtown.rms.tdi.TimingRegatta#getShortName()
	 * @see #getTimingRegatta()
	 * @generated
	 */
	EAttribute getTimingRegatta_ShortName();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingStation <em>Timing Station</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Station</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation
	 * @generated
	 */
	EClass getTimingStation();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getId()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_Id();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingStation#getCrossing <em>Crossing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Crossing</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getCrossing()
	 * @see #getTimingStation()
	 * @generated
	 */
	EReference getTimingStation_Crossing();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getName()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getRaceCourseId <em>Race Course Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Race Course Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getRaceCourseId()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_RaceCourseId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getMilestoneId <em>Milestone Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Milestone Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getMilestoneId()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_MilestoneId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getVersionId <em>Version Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Version Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getVersionId()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_VersionId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getPosition <em>Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getPosition()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_Position();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStation#getProgressDistance <em>Progress Distance</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Progress Distance</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getProgressDistance()
	 * @see #getTimingStation()
	 * @generated
	 */
	EAttribute getTimingStation_ProgressDistance();

	/**
	 * Returns the meta object for the container reference '{@link org.rowtown.rms.tdi.TimingStation#getTimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Timing Regatta</em>'.
	 * @see org.rowtown.rms.tdi.TimingStation#getTimingRegatta()
	 * @see #getTimingStation()
	 * @generated
	 */
	EReference getTimingStation_TimingRegatta();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Race</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace
	 * @generated
	 */
	EClass getTimingRace();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getId()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_Id();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingRace#getTimingRacingCrew <em>Timing Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Timing Racing Crew</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getTimingRacingCrew()
	 * @see #getTimingRace()
	 * @generated
	 */
	EReference getTimingRace_TimingRacingCrew();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getEventId <em>Event Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Event Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getEventId()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_EventId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getStageId <em>Stage Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stage Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getStageId()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_StageId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getRaceId <em>Race Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Race Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getRaceId()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_RaceId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getName()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getRaceNumber <em>Race Number</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Race Number</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getRaceNumber()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_RaceNumber();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getProgressionRule <em>Progression Rule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Progression Rule</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getProgressionRule()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_ProgressionRule();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getWinningTime <em>Winning Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Winning Time</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getWinningTime()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_WinningTime();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getTimingMethod <em>Timing Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Timing Method</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getTimingMethod()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_TimingMethod();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getStatus <em>Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Status</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getStatus()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_Status();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getShellType <em>Shell Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Shell Type</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getShellType()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_ShellType();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getScheduledDate <em>Scheduled Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Scheduled Date</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getScheduledDate()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_ScheduledDate();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRace#getScheduledTime <em>Scheduled Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Scheduled Time</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getScheduledTime()
	 * @see #getTimingRace()
	 * @generated
	 */
	EAttribute getTimingRace_ScheduledTime();

	/**
	 * Returns the meta object for the container reference '{@link org.rowtown.rms.tdi.TimingRace#getTimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Timing Regatta</em>'.
	 * @see org.rowtown.rms.tdi.TimingRace#getTimingRegatta()
	 * @see #getTimingRace()
	 * @generated
	 */
	EReference getTimingRace_TimingRegatta();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingRacingCrew <em>Timing Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Racing Crew</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew
	 * @generated
	 */
	EClass getTimingRacingCrew();

	/**
	 * Returns the meta object for the containment reference list '{@link org.rowtown.rms.tdi.TimingRacingCrew#getException <em>Exception</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Exception</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getException()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EReference getTimingRacingCrew_Exception();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getBowOrLaneNumber <em>Bow Or Lane Number</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Bow Or Lane Number</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getBowOrLaneNumber()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_BowOrLaneNumber();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getName()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getStatusId <em>Status Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Status Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getStatusId()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_StatusId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getStrokeName <em>Stroke Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stroke Name</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getStrokeName()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_StrokeName();

	/**
	 * Returns the meta object for the container reference '{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Timing Race</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EReference getTimingRacingCrew_TimingRace();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getComments <em>Comments</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Comments</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getComments()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_Comments();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingStatus <em>Timing Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Timing Status</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getTimingStatus()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_TimingStatus();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingRacingCrew#getEligibilityStatus <em>Eligibility Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Eligibility Status</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getEligibilityStatus()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EAttribute getTimingRacingCrew_EligibilityStatus();

	/**
	 * Returns the meta object for the reference '{@link org.rowtown.rms.tdi.TimingRacingCrew#getCrossing <em>Crossing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Crossing</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getCrossing()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EReference getTimingRacingCrew_Crossing();

	/**
	 * Returns the meta object for the reference '{@link org.rowtown.rms.tdi.TimingRacingCrew#getPenalty <em>Penalty</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Penalty</em>'.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getPenalty()
	 * @see #getTimingRacingCrew()
	 * @generated
	 */
	EReference getTimingRacingCrew_Penalty();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.Crossing <em>Crossing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Crossing</em>'.
	 * @see org.rowtown.rms.tdi.Crossing
	 * @generated
	 */
	EClass getCrossing();

	/**
	 * Returns the meta object for the containment reference '{@link org.rowtown.rms.tdi.Crossing#getIdentification <em>Identification</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Identification</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getIdentification()
	 * @see #getCrossing()
	 * @generated
	 */
	EReference getCrossing_Identification();

	/**
	 * Returns the meta object for the containment reference '{@link org.rowtown.rms.tdi.Crossing#getTimeCapture <em>Time Capture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Time Capture</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getTimeCapture()
	 * @see #getCrossing()
	 * @generated
	 */
	EReference getCrossing_TimeCapture();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Crossing#getCaptureStatus <em>Capture Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Capture Status</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getCaptureStatus()
	 * @see #getCrossing()
	 * @generated
	 */
	EAttribute getCrossing_CaptureStatus();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Crossing#getPublishStatus <em>Publish Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Publish Status</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getPublishStatus()
	 * @see #getCrossing()
	 * @generated
	 */
	EAttribute getCrossing_PublishStatus();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Crossing#getLastModifiedDate <em>Last Modified Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Last Modified Date</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getLastModifiedDate()
	 * @see #getCrossing()
	 * @generated
	 */
	EAttribute getCrossing_LastModifiedDate();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Crossing#getLastModifiedTime <em>Last Modified Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Last Modified Time</em>'.
	 * @see org.rowtown.rms.tdi.Crossing#getLastModifiedTime()
	 * @see #getCrossing()
	 * @generated
	 */
	EAttribute getCrossing_LastModifiedTime();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.CrewIdentifier <em>Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Crew Identifier</em>'.
	 * @see org.rowtown.rms.tdi.CrewIdentifier
	 * @generated
	 */
	EClass getCrewIdentifier();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.CrewIdentifier#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see org.rowtown.rms.tdi.CrewIdentifier#getId()
	 * @see #getCrewIdentifier()
	 * @generated
	 */
	EAttribute getCrewIdentifier_Id();

	/**
	 * Returns the meta object for the '{@link org.rowtown.rms.tdi.CrewIdentifier#resolveRacingCrew() <em>Resolve Racing Crew</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Resolve Racing Crew</em>' operation.
	 * @see org.rowtown.rms.tdi.CrewIdentifier#resolveRacingCrew()
	 * @generated
	 */
	EOperation getCrewIdentifier__ResolveRacingCrew();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.RaceCrewIdentifier <em>Race Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Race Crew Identifier</em>'.
	 * @see org.rowtown.rms.tdi.RaceCrewIdentifier
	 * @generated
	 */
	EClass getRaceCrewIdentifier();

	/**
	 * Returns the meta object for the containment reference '{@link org.rowtown.rms.tdi.RaceCrewIdentifier#getRaceKey <em>Race Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Race Key</em>'.
	 * @see org.rowtown.rms.tdi.RaceCrewIdentifier#getRaceKey()
	 * @see #getRaceCrewIdentifier()
	 * @generated
	 */
	EReference getRaceCrewIdentifier_RaceKey();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.RegattaCrewIdentifier <em>Regatta Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Regatta Crew Identifier</em>'.
	 * @see org.rowtown.rms.tdi.RegattaCrewIdentifier
	 * @generated
	 */
	EClass getRegattaCrewIdentifier();

	/**
	 * Returns the meta object for the containment reference '{@link org.rowtown.rms.tdi.RegattaCrewIdentifier#getRegattaKey <em>Regatta Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Regatta Key</em>'.
	 * @see org.rowtown.rms.tdi.RegattaCrewIdentifier#getRegattaKey()
	 * @see #getRegattaCrewIdentifier()
	 * @generated
	 */
	EReference getRegattaCrewIdentifier_RegattaKey();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.Observation <em>Observation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Observation</em>'.
	 * @see org.rowtown.rms.tdi.Observation
	 * @generated
	 */
	EClass getObservation();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Observation#getCreated <em>Created</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Created</em>'.
	 * @see org.rowtown.rms.tdi.Observation#getCreated()
	 * @see #getObservation()
	 * @generated
	 */
	EAttribute getObservation_Created();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.Observation#getComment <em>Comment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Comment</em>'.
	 * @see org.rowtown.rms.tdi.Observation#getComment()
	 * @see #getObservation()
	 * @generated
	 */
	EAttribute getObservation_Comment();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimeCapture <em>Time Capture</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Time Capture</em>'.
	 * @see org.rowtown.rms.tdi.TimeCapture
	 * @generated
	 */
	EClass getTimeCapture();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimeCapture#getTime <em>Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Time</em>'.
	 * @see org.rowtown.rms.tdi.TimeCapture#getTime()
	 * @see #getTimeCapture()
	 * @generated
	 */
	EAttribute getTimeCapture_Time();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimeCapture#getTimeContent <em>Time Content</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Time Content</em>'.
	 * @see org.rowtown.rms.tdi.TimeCapture#getTimeContent()
	 * @see #getTimeCapture()
	 * @generated
	 */
	EAttribute getTimeCapture_TimeContent();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.CrewIdentification <em>Crew Identification</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Crew Identification</em>'.
	 * @see org.rowtown.rms.tdi.CrewIdentification
	 * @generated
	 */
	EClass getCrewIdentification();

	/**
	 * Returns the meta object for the containment reference '{@link org.rowtown.rms.tdi.CrewIdentification#getIdentifier <em>Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Identifier</em>'.
	 * @see org.rowtown.rms.tdi.CrewIdentification#getIdentifier()
	 * @see #getCrewIdentification()
	 * @generated
	 */
	EReference getCrewIdentification_Identifier();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.RegattaKey <em>Regatta Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Regatta Key</em>'.
	 * @see org.rowtown.rms.tdi.RegattaKey
	 * @generated
	 */
	EClass getRegattaKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.RegattaKey#getRegattaId <em>Regatta Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Regatta Id</em>'.
	 * @see org.rowtown.rms.tdi.RegattaKey#getRegattaId()
	 * @see #getRegattaKey()
	 * @generated
	 */
	EAttribute getRegattaKey_RegattaId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.RegattaKey#getYear <em>Year</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Year</em>'.
	 * @see org.rowtown.rms.tdi.RegattaKey#getYear()
	 * @see #getRegattaKey()
	 * @generated
	 */
	EAttribute getRegattaKey_Year();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.RegattaKey#getMonth <em>Month</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Month</em>'.
	 * @see org.rowtown.rms.tdi.RegattaKey#getMonth()
	 * @see #getRegattaKey()
	 * @generated
	 */
	EAttribute getRegattaKey_Month();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.RegattaKey#getDay <em>Day</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Day</em>'.
	 * @see org.rowtown.rms.tdi.RegattaKey#getDay()
	 * @see #getRegattaKey()
	 * @generated
	 */
	EAttribute getRegattaKey_Day();

	/**
	 * Returns the meta object for the '{@link org.rowtown.rms.tdi.RegattaKey#isFullySpecified() <em>Is Fully Specified</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Is Fully Specified</em>' operation.
	 * @see org.rowtown.rms.tdi.RegattaKey#isFullySpecified()
	 * @generated
	 */
	EOperation getRegattaKey__IsFullySpecified();

	/**
	 * Returns the meta object for the '{@link org.rowtown.rms.tdi.RegattaKey#getId() <em>Get Id</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Get Id</em>' operation.
	 * @see org.rowtown.rms.tdi.RegattaKey#getId()
	 * @generated
	 */
	EOperation getRegattaKey__GetId();

	/**
	 * Returns the meta object for the '{@link org.rowtown.rms.tdi.RegattaKey#toRegattaNameString() <em>To Regatta Name String</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>To Regatta Name String</em>' operation.
	 * @see org.rowtown.rms.tdi.RegattaKey#toRegattaNameString()
	 * @generated
	 */
	EOperation getRegattaKey__ToRegattaNameString();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.RaceCourseKey <em>Race Course Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Race Course Key</em>'.
	 * @see org.rowtown.rms.tdi.RaceCourseKey
	 * @generated
	 */
	EClass getRaceCourseKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.RaceCourseKey#getRaceCourseId <em>Race Course Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Race Course Id</em>'.
	 * @see org.rowtown.rms.tdi.RaceCourseKey#getRaceCourseId()
	 * @see #getRaceCourseKey()
	 * @generated
	 */
	EAttribute getRaceCourseKey_RaceCourseId();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingMilestoneKey <em>Timing Milestone Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Milestone Key</em>'.
	 * @see org.rowtown.rms.tdi.TimingMilestoneKey
	 * @generated
	 */
	EClass getTimingMilestoneKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingMilestoneKey#getMilestoneId <em>Milestone Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Milestone Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingMilestoneKey#getMilestoneId()
	 * @see #getTimingMilestoneKey()
	 * @generated
	 */
	EAttribute getTimingMilestoneKey_MilestoneId();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimingStationKey <em>Timing Station Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timing Station Key</em>'.
	 * @see org.rowtown.rms.tdi.TimingStationKey
	 * @generated
	 */
	EClass getTimingStationKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimingStationKey#getVersionId <em>Version Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Version Id</em>'.
	 * @see org.rowtown.rms.tdi.TimingStationKey#getVersionId()
	 * @see #getTimingStationKey()
	 * @generated
	 */
	EAttribute getTimingStationKey_VersionId();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimedRaceKey <em>Timed Race Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timed Race Key</em>'.
	 * @see org.rowtown.rms.tdi.TimedRaceKey
	 * @generated
	 */
	EClass getTimedRaceKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimedRaceKey#getEventId <em>Event Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Event Id</em>'.
	 * @see org.rowtown.rms.tdi.TimedRaceKey#getEventId()
	 * @see #getTimedRaceKey()
	 * @generated
	 */
	EAttribute getTimedRaceKey_EventId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimedRaceKey#getStageId <em>Stage Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Stage Id</em>'.
	 * @see org.rowtown.rms.tdi.TimedRaceKey#getStageId()
	 * @see #getTimedRaceKey()
	 * @generated
	 */
	EAttribute getTimedRaceKey_StageId();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimedRaceKey#getRaceId <em>Race Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Race Id</em>'.
	 * @see org.rowtown.rms.tdi.TimedRaceKey#getRaceId()
	 * @see #getTimedRaceKey()
	 * @generated
	 */
	EAttribute getTimedRaceKey_RaceId();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.TimedRacingCrewKey <em>Timed Racing Crew Key</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Timed Racing Crew Key</em>'.
	 * @see org.rowtown.rms.tdi.TimedRacingCrewKey
	 * @generated
	 */
	EClass getTimedRacingCrewKey();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.TimedRacingCrewKey#getLaneOrBowNumber <em>Lane Or Bow Number</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lane Or Bow Number</em>'.
	 * @see org.rowtown.rms.tdi.TimedRacingCrewKey#getLaneOrBowNumber()
	 * @see #getTimedRacingCrewKey()
	 * @generated
	 */
	EAttribute getTimedRacingCrewKey_LaneOrBowNumber();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.ResultsException <em>Results Exception</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Results Exception</em>'.
	 * @see org.rowtown.rms.tdi.ResultsException
	 * @generated
	 */
	EClass getResultsException();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.ResultsException#getMessage <em>Message</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Message</em>'.
	 * @see org.rowtown.rms.tdi.ResultsException#getMessage()
	 * @see #getResultsException()
	 * @generated
	 */
	EAttribute getResultsException_Message();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.ResultsException#getSeverity <em>Severity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Severity</em>'.
	 * @see org.rowtown.rms.tdi.ResultsException#getSeverity()
	 * @see #getResultsException()
	 * @generated
	 */
	EAttribute getResultsException_Severity();

	/**
	 * Returns the meta object for the container reference '{@link org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew <em>Timed Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the container reference '<em>Timed Racing Crew</em>'.
	 * @see org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew()
	 * @see #getResultsException()
	 * @generated
	 */
	EReference getResultsException_TimedRacingCrew();

	/**
	 * Returns the meta object for class '{@link org.rowtown.rms.tdi.PenaltyAssessment <em>Penalty Assessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Penalty Assessment</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment
	 * @generated
	 */
	EClass getPenaltyAssessment();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.PenaltyAssessment#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment#getType()
	 * @see #getPenaltyAssessment()
	 * @generated
	 */
	EAttribute getPenaltyAssessment_Type();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.PenaltyAssessment#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment#getName()
	 * @see #getPenaltyAssessment()
	 * @generated
	 */
	EAttribute getPenaltyAssessment_Name();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.PenaltyAssessment#getCode <em>Code</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Code</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment#getCode()
	 * @see #getPenaltyAssessment()
	 * @generated
	 */
	EAttribute getPenaltyAssessment_Code();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.PenaltyAssessment#getDescription <em>Description</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Description</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment#getDescription()
	 * @see #getPenaltyAssessment()
	 * @generated
	 */
	EAttribute getPenaltyAssessment_Description();

	/**
	 * Returns the meta object for the attribute '{@link org.rowtown.rms.tdi.PenaltyAssessment#getAssessment <em>Assessment</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Assessment</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment#getAssessment()
	 * @see #getPenaltyAssessment()
	 * @generated
	 */
	EAttribute getPenaltyAssessment_Assessment();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.ResultsVersion <em>Results Version</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Results Version</em>'.
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @generated
	 */
	EEnum getResultsVersion();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.MilestonePosition <em>Milestone Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Milestone Position</em>'.
	 * @see org.rowtown.rms.tdi.MilestonePosition
	 * @generated
	 */
	EEnum getMilestonePosition();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.TimeContent <em>Time Content</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Time Content</em>'.
	 * @see org.rowtown.rms.tdi.TimeContent
	 * @generated
	 */
	EEnum getTimeContent();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.CaptureStatus <em>Capture Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Capture Status</em>'.
	 * @see org.rowtown.rms.tdi.CaptureStatus
	 * @generated
	 */
	EEnum getCaptureStatus();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.PublishStatus <em>Publish Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Publish Status</em>'.
	 * @see org.rowtown.rms.tdi.PublishStatus
	 * @generated
	 */
	EEnum getPublishStatus();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.RaceStatus <em>Race Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Race Status</em>'.
	 * @see org.rowtown.rms.tdi.RaceStatus
	 * @generated
	 */
	EEnum getRaceStatus();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.EligibilityStatus <em>Eligibility Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Eligibility Status</em>'.
	 * @see org.rowtown.rms.tdi.EligibilityStatus
	 * @generated
	 */
	EEnum getEligibilityStatus();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.TimingStatus <em>Timing Status</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Timing Status</em>'.
	 * @see org.rowtown.rms.tdi.TimingStatus
	 * @generated
	 */
	EEnum getTimingStatus();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.ShellType <em>Shell Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Shell Type</em>'.
	 * @see org.rowtown.rms.tdi.ShellType
	 * @generated
	 */
	EEnum getShellType();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.TimingMethod <em>Timing Method</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Timing Method</em>'.
	 * @see org.rowtown.rms.tdi.TimingMethod
	 * @generated
	 */
	EEnum getTimingMethod();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.Severity <em>Severity</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Severity</em>'.
	 * @see org.rowtown.rms.tdi.Severity
	 * @generated
	 */
	EEnum getSeverity();

	/**
	 * Returns the meta object for enum '{@link org.rowtown.rms.tdi.PenaltyType <em>Penalty Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Penalty Type</em>'.
	 * @see org.rowtown.rms.tdi.PenaltyType
	 * @generated
	 */
	EEnum getPenaltyType();

	/**
	 * Returns the meta object for data type '{@link java.time.LocalDate <em>Local Date</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Local Date</em>'.
	 * @see java.time.LocalDate
	 * @model instanceClass="java.time.LocalDate"
	 * @generated
	 */
	EDataType getLocalDate();

	/**
	 * Returns the meta object for data type '{@link java.time.LocalTime <em>Local Time</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for data type '<em>Local Time</em>'.
	 * @see java.time.LocalTime
	 * @model instanceClass="java.time.LocalTime"
	 * @generated
	 */
	EDataType getLocalTime();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	TimingDataInterchangeFactory getTimingDataInterchangeFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl <em>Timing Regatta</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingRegattaImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRegatta()
		 * @generated
		 */
		EClass TIMING_REGATTA = eINSTANCE.getTimingRegatta();

		/**
		 * The meta object literal for the '<em><b>Timing Station</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_REGATTA__TIMING_STATION = eINSTANCE.getTimingRegatta_TimingStation();

		/**
		 * The meta object literal for the '<em><b>Timing Race</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_REGATTA__TIMING_RACE = eINSTANCE.getTimingRegatta_TimingRace();

		/**
		 * The meta object literal for the '<em><b>Penalty</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_REGATTA__PENALTY = eINSTANCE.getTimingRegatta_Penalty();

		/**
		 * The meta object literal for the '<em><b>Regatta Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_REGATTA__REGATTA_ID = eINSTANCE.getTimingRegatta_RegattaId();

		/**
		 * The meta object literal for the '<em><b>Day</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_REGATTA__DAY = eINSTANCE.getTimingRegatta_Day();

		/**
		 * The meta object literal for the '<em><b>Month</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_REGATTA__MONTH = eINSTANCE.getTimingRegatta_Month();

		/**
		 * The meta object literal for the '<em><b>Year</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_REGATTA__YEAR = eINSTANCE.getTimingRegatta_Year();

		/**
		 * The meta object literal for the '<em><b>Short Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_REGATTA__SHORT_NAME = eINSTANCE.getTimingRegatta_ShortName();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingStationImpl <em>Timing Station</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingStationImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStation()
		 * @generated
		 */
		EClass TIMING_STATION = eINSTANCE.getTimingStation();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__ID = eINSTANCE.getTimingStation_Id();

		/**
		 * The meta object literal for the '<em><b>Crossing</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_STATION__CROSSING = eINSTANCE.getTimingStation_Crossing();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__NAME = eINSTANCE.getTimingStation_Name();

		/**
		 * The meta object literal for the '<em><b>Race Course Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__RACE_COURSE_ID = eINSTANCE.getTimingStation_RaceCourseId();

		/**
		 * The meta object literal for the '<em><b>Milestone Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__MILESTONE_ID = eINSTANCE.getTimingStation_MilestoneId();

		/**
		 * The meta object literal for the '<em><b>Version Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__VERSION_ID = eINSTANCE.getTimingStation_VersionId();

		/**
		 * The meta object literal for the '<em><b>Position</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__POSITION = eINSTANCE.getTimingStation_Position();

		/**
		 * The meta object literal for the '<em><b>Progress Distance</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION__PROGRESS_DISTANCE = eINSTANCE.getTimingStation_ProgressDistance();

		/**
		 * The meta object literal for the '<em><b>Timing Regatta</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_STATION__TIMING_REGATTA = eINSTANCE.getTimingStation_TimingRegatta();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingRaceImpl <em>Timing Race</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingRaceImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRace()
		 * @generated
		 */
		EClass TIMING_RACE = eINSTANCE.getTimingRace();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__ID = eINSTANCE.getTimingRace_Id();

		/**
		 * The meta object literal for the '<em><b>Timing Racing Crew</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACE__TIMING_RACING_CREW = eINSTANCE.getTimingRace_TimingRacingCrew();

		/**
		 * The meta object literal for the '<em><b>Event Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__EVENT_ID = eINSTANCE.getTimingRace_EventId();

		/**
		 * The meta object literal for the '<em><b>Stage Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__STAGE_ID = eINSTANCE.getTimingRace_StageId();

		/**
		 * The meta object literal for the '<em><b>Race Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__RACE_ID = eINSTANCE.getTimingRace_RaceId();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__NAME = eINSTANCE.getTimingRace_Name();

		/**
		 * The meta object literal for the '<em><b>Race Number</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__RACE_NUMBER = eINSTANCE.getTimingRace_RaceNumber();

		/**
		 * The meta object literal for the '<em><b>Progression Rule</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__PROGRESSION_RULE = eINSTANCE.getTimingRace_ProgressionRule();

		/**
		 * The meta object literal for the '<em><b>Winning Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__WINNING_TIME = eINSTANCE.getTimingRace_WinningTime();

		/**
		 * The meta object literal for the '<em><b>Timing Method</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__TIMING_METHOD = eINSTANCE.getTimingRace_TimingMethod();

		/**
		 * The meta object literal for the '<em><b>Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__STATUS = eINSTANCE.getTimingRace_Status();

		/**
		 * The meta object literal for the '<em><b>Shell Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__SHELL_TYPE = eINSTANCE.getTimingRace_ShellType();

		/**
		 * The meta object literal for the '<em><b>Scheduled Date</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__SCHEDULED_DATE = eINSTANCE.getTimingRace_ScheduledDate();

		/**
		 * The meta object literal for the '<em><b>Scheduled Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACE__SCHEDULED_TIME = eINSTANCE.getTimingRace_ScheduledTime();

		/**
		 * The meta object literal for the '<em><b>Timing Regatta</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACE__TIMING_REGATTA = eINSTANCE.getTimingRace_TimingRegatta();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl <em>Timing Racing Crew</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingRacingCrewImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingRacingCrew()
		 * @generated
		 */
		EClass TIMING_RACING_CREW = eINSTANCE.getTimingRacingCrew();

		/**
		 * The meta object literal for the '<em><b>Exception</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACING_CREW__EXCEPTION = eINSTANCE.getTimingRacingCrew_Exception();

		/**
		 * The meta object literal for the '<em><b>Bow Or Lane Number</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__BOW_OR_LANE_NUMBER = eINSTANCE.getTimingRacingCrew_BowOrLaneNumber();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__NAME = eINSTANCE.getTimingRacingCrew_Name();

		/**
		 * The meta object literal for the '<em><b>Status Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__STATUS_ID = eINSTANCE.getTimingRacingCrew_StatusId();

		/**
		 * The meta object literal for the '<em><b>Stroke Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__STROKE_NAME = eINSTANCE.getTimingRacingCrew_StrokeName();

		/**
		 * The meta object literal for the '<em><b>Timing Race</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACING_CREW__TIMING_RACE = eINSTANCE.getTimingRacingCrew_TimingRace();

		/**
		 * The meta object literal for the '<em><b>Comments</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__COMMENTS = eINSTANCE.getTimingRacingCrew_Comments();

		/**
		 * The meta object literal for the '<em><b>Timing Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__TIMING_STATUS = eINSTANCE.getTimingRacingCrew_TimingStatus();

		/**
		 * The meta object literal for the '<em><b>Eligibility Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_RACING_CREW__ELIGIBILITY_STATUS = eINSTANCE.getTimingRacingCrew_EligibilityStatus();

		/**
		 * The meta object literal for the '<em><b>Crossing</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACING_CREW__CROSSING = eINSTANCE.getTimingRacingCrew_Crossing();

		/**
		 * The meta object literal for the '<em><b>Penalty</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TIMING_RACING_CREW__PENALTY = eINSTANCE.getTimingRacingCrew_Penalty();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.CrossingImpl <em>Crossing</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.CrossingImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrossing()
		 * @generated
		 */
		EClass CROSSING = eINSTANCE.getCrossing();

		/**
		 * The meta object literal for the '<em><b>Identification</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CROSSING__IDENTIFICATION = eINSTANCE.getCrossing_Identification();

		/**
		 * The meta object literal for the '<em><b>Time Capture</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CROSSING__TIME_CAPTURE = eINSTANCE.getCrossing_TimeCapture();

		/**
		 * The meta object literal for the '<em><b>Capture Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CROSSING__CAPTURE_STATUS = eINSTANCE.getCrossing_CaptureStatus();

		/**
		 * The meta object literal for the '<em><b>Publish Status</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CROSSING__PUBLISH_STATUS = eINSTANCE.getCrossing_PublishStatus();

		/**
		 * The meta object literal for the '<em><b>Last Modified Date</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CROSSING__LAST_MODIFIED_DATE = eINSTANCE.getCrossing_LastModifiedDate();

		/**
		 * The meta object literal for the '<em><b>Last Modified Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CROSSING__LAST_MODIFIED_TIME = eINSTANCE.getCrossing_LastModifiedTime();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.CrewIdentifierImpl <em>Crew Identifier</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.CrewIdentifierImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrewIdentifier()
		 * @generated
		 */
		EClass CREW_IDENTIFIER = eINSTANCE.getCrewIdentifier();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CREW_IDENTIFIER__ID = eINSTANCE.getCrewIdentifier_Id();

		/**
		 * The meta object literal for the '<em><b>Resolve Racing Crew</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation CREW_IDENTIFIER___RESOLVE_RACING_CREW = eINSTANCE.getCrewIdentifier__ResolveRacingCrew();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.RaceCrewIdentifierImpl <em>Race Crew Identifier</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.RaceCrewIdentifierImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceCrewIdentifier()
		 * @generated
		 */
		EClass RACE_CREW_IDENTIFIER = eINSTANCE.getRaceCrewIdentifier();

		/**
		 * The meta object literal for the '<em><b>Race Key</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RACE_CREW_IDENTIFIER__RACE_KEY = eINSTANCE.getRaceCrewIdentifier_RaceKey();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.RegattaCrewIdentifierImpl <em>Regatta Crew Identifier</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.RegattaCrewIdentifierImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRegattaCrewIdentifier()
		 * @generated
		 */
		EClass REGATTA_CREW_IDENTIFIER = eINSTANCE.getRegattaCrewIdentifier();

		/**
		 * The meta object literal for the '<em><b>Regatta Key</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REGATTA_CREW_IDENTIFIER__REGATTA_KEY = eINSTANCE.getRegattaCrewIdentifier_RegattaKey();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.ObservationImpl <em>Observation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.ObservationImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getObservation()
		 * @generated
		 */
		EClass OBSERVATION = eINSTANCE.getObservation();

		/**
		 * The meta object literal for the '<em><b>Created</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION__CREATED = eINSTANCE.getObservation_Created();

		/**
		 * The meta object literal for the '<em><b>Comment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OBSERVATION__COMMENT = eINSTANCE.getObservation_Comment();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimeCaptureImpl <em>Time Capture</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimeCaptureImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimeCapture()
		 * @generated
		 */
		EClass TIME_CAPTURE = eINSTANCE.getTimeCapture();

		/**
		 * The meta object literal for the '<em><b>Time</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIME_CAPTURE__TIME = eINSTANCE.getTimeCapture_Time();

		/**
		 * The meta object literal for the '<em><b>Time Content</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIME_CAPTURE__TIME_CONTENT = eINSTANCE.getTimeCapture_TimeContent();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.CrewIdentificationImpl <em>Crew Identification</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.CrewIdentificationImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCrewIdentification()
		 * @generated
		 */
		EClass CREW_IDENTIFICATION = eINSTANCE.getCrewIdentification();

		/**
		 * The meta object literal for the '<em><b>Identifier</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CREW_IDENTIFICATION__IDENTIFIER = eINSTANCE.getCrewIdentification_Identifier();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.RegattaKeyImpl <em>Regatta Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.RegattaKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRegattaKey()
		 * @generated
		 */
		EClass REGATTA_KEY = eINSTANCE.getRegattaKey();

		/**
		 * The meta object literal for the '<em><b>Regatta Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGATTA_KEY__REGATTA_ID = eINSTANCE.getRegattaKey_RegattaId();

		/**
		 * The meta object literal for the '<em><b>Year</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGATTA_KEY__YEAR = eINSTANCE.getRegattaKey_Year();

		/**
		 * The meta object literal for the '<em><b>Month</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGATTA_KEY__MONTH = eINSTANCE.getRegattaKey_Month();

		/**
		 * The meta object literal for the '<em><b>Day</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REGATTA_KEY__DAY = eINSTANCE.getRegattaKey_Day();

		/**
		 * The meta object literal for the '<em><b>Is Fully Specified</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REGATTA_KEY___IS_FULLY_SPECIFIED = eINSTANCE.getRegattaKey__IsFullySpecified();

		/**
		 * The meta object literal for the '<em><b>Get Id</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REGATTA_KEY___GET_ID = eINSTANCE.getRegattaKey__GetId();

		/**
		 * The meta object literal for the '<em><b>To Regatta Name String</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation REGATTA_KEY___TO_REGATTA_NAME_STRING = eINSTANCE.getRegattaKey__ToRegattaNameString();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.RaceCourseKeyImpl <em>Race Course Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.RaceCourseKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceCourseKey()
		 * @generated
		 */
		EClass RACE_COURSE_KEY = eINSTANCE.getRaceCourseKey();

		/**
		 * The meta object literal for the '<em><b>Race Course Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RACE_COURSE_KEY__RACE_COURSE_ID = eINSTANCE.getRaceCourseKey_RaceCourseId();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingMilestoneKeyImpl <em>Timing Milestone Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingMilestoneKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingMilestoneKey()
		 * @generated
		 */
		EClass TIMING_MILESTONE_KEY = eINSTANCE.getTimingMilestoneKey();

		/**
		 * The meta object literal for the '<em><b>Milestone Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_MILESTONE_KEY__MILESTONE_ID = eINSTANCE.getTimingMilestoneKey_MilestoneId();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimingStationKeyImpl <em>Timing Station Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimingStationKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStationKey()
		 * @generated
		 */
		EClass TIMING_STATION_KEY = eINSTANCE.getTimingStationKey();

		/**
		 * The meta object literal for the '<em><b>Version Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMING_STATION_KEY__VERSION_ID = eINSTANCE.getTimingStationKey_VersionId();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimedRaceKeyImpl <em>Timed Race Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimedRaceKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimedRaceKey()
		 * @generated
		 */
		EClass TIMED_RACE_KEY = eINSTANCE.getTimedRaceKey();

		/**
		 * The meta object literal for the '<em><b>Event Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMED_RACE_KEY__EVENT_ID = eINSTANCE.getTimedRaceKey_EventId();

		/**
		 * The meta object literal for the '<em><b>Stage Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMED_RACE_KEY__STAGE_ID = eINSTANCE.getTimedRaceKey_StageId();

		/**
		 * The meta object literal for the '<em><b>Race Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMED_RACE_KEY__RACE_ID = eINSTANCE.getTimedRaceKey_RaceId();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.TimedRacingCrewKeyImpl <em>Timed Racing Crew Key</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.TimedRacingCrewKeyImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimedRacingCrewKey()
		 * @generated
		 */
		EClass TIMED_RACING_CREW_KEY = eINSTANCE.getTimedRacingCrewKey();

		/**
		 * The meta object literal for the '<em><b>Lane Or Bow Number</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER = eINSTANCE.getTimedRacingCrewKey_LaneOrBowNumber();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.ResultsExceptionImpl <em>Results Exception</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.ResultsExceptionImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getResultsException()
		 * @generated
		 */
		EClass RESULTS_EXCEPTION = eINSTANCE.getResultsException();

		/**
		 * The meta object literal for the '<em><b>Message</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESULTS_EXCEPTION__MESSAGE = eINSTANCE.getResultsException_Message();

		/**
		 * The meta object literal for the '<em><b>Severity</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESULTS_EXCEPTION__SEVERITY = eINSTANCE.getResultsException_Severity();

		/**
		 * The meta object literal for the '<em><b>Timed Racing Crew</b></em>' container reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESULTS_EXCEPTION__TIMED_RACING_CREW = eINSTANCE.getResultsException_TimedRacingCrew();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.impl.PenaltyAssessmentImpl <em>Penalty Assessment</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.impl.PenaltyAssessmentImpl
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPenaltyAssessment()
		 * @generated
		 */
		EClass PENALTY_ASSESSMENT = eINSTANCE.getPenaltyAssessment();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PENALTY_ASSESSMENT__TYPE = eINSTANCE.getPenaltyAssessment_Type();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PENALTY_ASSESSMENT__NAME = eINSTANCE.getPenaltyAssessment_Name();

		/**
		 * The meta object literal for the '<em><b>Code</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PENALTY_ASSESSMENT__CODE = eINSTANCE.getPenaltyAssessment_Code();

		/**
		 * The meta object literal for the '<em><b>Description</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PENALTY_ASSESSMENT__DESCRIPTION = eINSTANCE.getPenaltyAssessment_Description();

		/**
		 * The meta object literal for the '<em><b>Assessment</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PENALTY_ASSESSMENT__ASSESSMENT = eINSTANCE.getPenaltyAssessment_Assessment();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.ResultsVersion <em>Results Version</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.ResultsVersion
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getResultsVersion()
		 * @generated
		 */
		EEnum RESULTS_VERSION = eINSTANCE.getResultsVersion();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.MilestonePosition <em>Milestone Position</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.MilestonePosition
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getMilestonePosition()
		 * @generated
		 */
		EEnum MILESTONE_POSITION = eINSTANCE.getMilestonePosition();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.TimeContent <em>Time Content</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.TimeContent
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimeContent()
		 * @generated
		 */
		EEnum TIME_CONTENT = eINSTANCE.getTimeContent();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.CaptureStatus <em>Capture Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.CaptureStatus
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getCaptureStatus()
		 * @generated
		 */
		EEnum CAPTURE_STATUS = eINSTANCE.getCaptureStatus();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.PublishStatus <em>Publish Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.PublishStatus
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPublishStatus()
		 * @generated
		 */
		EEnum PUBLISH_STATUS = eINSTANCE.getPublishStatus();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.RaceStatus <em>Race Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.RaceStatus
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getRaceStatus()
		 * @generated
		 */
		EEnum RACE_STATUS = eINSTANCE.getRaceStatus();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.EligibilityStatus <em>Eligibility Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.EligibilityStatus
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getEligibilityStatus()
		 * @generated
		 */
		EEnum ELIGIBILITY_STATUS = eINSTANCE.getEligibilityStatus();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.TimingStatus <em>Timing Status</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.TimingStatus
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingStatus()
		 * @generated
		 */
		EEnum TIMING_STATUS = eINSTANCE.getTimingStatus();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.ShellType <em>Shell Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.ShellType
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getShellType()
		 * @generated
		 */
		EEnum SHELL_TYPE = eINSTANCE.getShellType();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.TimingMethod <em>Timing Method</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.TimingMethod
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getTimingMethod()
		 * @generated
		 */
		EEnum TIMING_METHOD = eINSTANCE.getTimingMethod();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.Severity <em>Severity</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.Severity
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getSeverity()
		 * @generated
		 */
		EEnum SEVERITY = eINSTANCE.getSeverity();

		/**
		 * The meta object literal for the '{@link org.rowtown.rms.tdi.PenaltyType <em>Penalty Type</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see org.rowtown.rms.tdi.PenaltyType
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getPenaltyType()
		 * @generated
		 */
		EEnum PENALTY_TYPE = eINSTANCE.getPenaltyType();

		/**
		 * The meta object literal for the '<em>Local Date</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.time.LocalDate
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getLocalDate()
		 * @generated
		 */
		EDataType LOCAL_DATE = eINSTANCE.getLocalDate();

		/**
		 * The meta object literal for the '<em>Local Time</em>' data type.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see java.time.LocalTime
		 * @see org.rowtown.rms.tdi.impl.TimingDataInterchangePackageImpl#getLocalTime()
		 * @generated
		 */
		EDataType LOCAL_TIME = eINSTANCE.getLocalTime();

	}

} //TimingDataInterchangePackage
