/**
 */
package org.rowtown.rms.tdi.impl;

import java.time.LocalDate;
import java.time.LocalTime;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import org.rowtown.rms.tdi.CaptureStatus;
import org.rowtown.rms.tdi.CrewIdentification;
import org.rowtown.rms.tdi.CrewIdentifier;
import org.rowtown.rms.tdi.Crossing;
import org.rowtown.rms.tdi.EligibilityStatus;
import org.rowtown.rms.tdi.MilestonePosition;
import org.rowtown.rms.tdi.Observation;
import org.rowtown.rms.tdi.PenaltyAssessment;
import org.rowtown.rms.tdi.PenaltyType;
import org.rowtown.rms.tdi.PublishStatus;
import org.rowtown.rms.tdi.RaceCourseKey;
import org.rowtown.rms.tdi.RaceCrewIdentifier;
import org.rowtown.rms.tdi.RaceStatus;
import org.rowtown.rms.tdi.RegattaCrewIdentifier;
import org.rowtown.rms.tdi.RegattaKey;
import org.rowtown.rms.tdi.ResultsException;
import org.rowtown.rms.tdi.ResultsVersion;
import org.rowtown.rms.tdi.Severity;
import org.rowtown.rms.tdi.ShellType;
import org.rowtown.rms.tdi.TimeCapture;
import org.rowtown.rms.tdi.TimeContent;
import org.rowtown.rms.tdi.TimedRaceKey;
import org.rowtown.rms.tdi.TimedRacingCrewKey;
import org.rowtown.rms.tdi.TimingDataInterchangeFactory;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingMethod;
import org.rowtown.rms.tdi.TimingMilestoneKey;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRacingCrew;
import org.rowtown.rms.tdi.TimingRegatta;
import org.rowtown.rms.tdi.TimingStation;
import org.rowtown.rms.tdi.TimingStationKey;
import org.rowtown.rms.tdi.TimingStatus;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class TimingDataInterchangePackageImpl extends EPackageImpl implements TimingDataInterchangePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingRegattaEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingStationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingRaceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingRacingCrewEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass crossingEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass crewIdentifierEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass raceCrewIdentifierEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass regattaCrewIdentifierEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass observationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timeCaptureEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass crewIdentificationEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass regattaKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass raceCourseKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingMilestoneKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timingStationKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timedRaceKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass timedRacingCrewKeyEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resultsExceptionEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass penaltyAssessmentEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum resultsVersionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum milestonePositionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum timeContentEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum captureStatusEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum publishStatusEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum raceStatusEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum eligibilityStatusEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum timingStatusEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum shellTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum timingMethodEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum severityEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum penaltyTypeEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType localDateEDataType = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EDataType localTimeEDataType = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private TimingDataInterchangePackageImpl() {
		super(eNS_URI, TimingDataInterchangeFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link TimingDataInterchangePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static TimingDataInterchangePackage init() {
		if (isInited) return (TimingDataInterchangePackage)EPackage.Registry.INSTANCE.getEPackage(TimingDataInterchangePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredTimingDataInterchangePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		TimingDataInterchangePackageImpl theTimingDataInterchangePackage = registeredTimingDataInterchangePackage instanceof TimingDataInterchangePackageImpl ? (TimingDataInterchangePackageImpl)registeredTimingDataInterchangePackage : new TimingDataInterchangePackageImpl();

		isInited = true;

		// Create package meta-data objects
		theTimingDataInterchangePackage.createPackageContents();

		// Initialize created meta-data
		theTimingDataInterchangePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theTimingDataInterchangePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(TimingDataInterchangePackage.eNS_URI, theTimingDataInterchangePackage);
		return theTimingDataInterchangePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingRegatta() {
		return timingRegattaEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRegatta_TimingStation() {
		return (EReference)timingRegattaEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRegatta_TimingRace() {
		return (EReference)timingRegattaEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRegatta_Penalty() {
		return (EReference)timingRegattaEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRegatta_RegattaId() {
		return (EAttribute)timingRegattaEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRegatta_Day() {
		return (EAttribute)timingRegattaEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRegatta_Month() {
		return (EAttribute)timingRegattaEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRegatta_Year() {
		return (EAttribute)timingRegattaEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRegatta_ShortName() {
		return (EAttribute)timingRegattaEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingStation() {
		return timingStationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_Id() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingStation_Crossing() {
		return (EReference)timingStationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_Name() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_RaceCourseId() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_MilestoneId() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_VersionId() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_Position() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStation_ProgressDistance() {
		return (EAttribute)timingStationEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingStation_TimingRegatta() {
		return (EReference)timingStationEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingRace() {
		return timingRaceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_Id() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRace_TimingRacingCrew() {
		return (EReference)timingRaceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_EventId() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_StageId() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_RaceId() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_Name() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_RaceNumber() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_ProgressionRule() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_WinningTime() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_TimingMethod() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_Status() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_ShellType() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_ScheduledDate() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRace_ScheduledTime() {
		return (EAttribute)timingRaceEClass.getEStructuralFeatures().get(13);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRace_TimingRegatta() {
		return (EReference)timingRaceEClass.getEStructuralFeatures().get(14);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingRacingCrew() {
		return timingRacingCrewEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRacingCrew_Exception() {
		return (EReference)timingRacingCrewEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_BowOrLaneNumber() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_Name() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_StatusId() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_StrokeName() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRacingCrew_TimingRace() {
		return (EReference)timingRacingCrewEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_Comments() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_TimingStatus() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingRacingCrew_EligibilityStatus() {
		return (EAttribute)timingRacingCrewEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRacingCrew_Crossing() {
		return (EReference)timingRacingCrewEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTimingRacingCrew_Penalty() {
		return (EReference)timingRacingCrewEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCrossing() {
		return crossingEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCrossing_Identification() {
		return (EReference)crossingEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCrossing_TimeCapture() {
		return (EReference)crossingEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCrossing_CaptureStatus() {
		return (EAttribute)crossingEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCrossing_PublishStatus() {
		return (EAttribute)crossingEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCrossing_LastModifiedDate() {
		return (EAttribute)crossingEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCrossing_LastModifiedTime() {
		return (EAttribute)crossingEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCrewIdentifier() {
		return crewIdentifierEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCrewIdentifier_Id() {
		return (EAttribute)crewIdentifierEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getCrewIdentifier__ResolveRacingCrew() {
		return crewIdentifierEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRaceCrewIdentifier() {
		return raceCrewIdentifierEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRaceCrewIdentifier_RaceKey() {
		return (EReference)raceCrewIdentifierEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRegattaCrewIdentifier() {
		return regattaCrewIdentifierEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRegattaCrewIdentifier_RegattaKey() {
		return (EReference)regattaCrewIdentifierEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getObservation() {
		return observationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservation_Created() {
		return (EAttribute)observationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getObservation_Comment() {
		return (EAttribute)observationEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimeCapture() {
		return timeCaptureEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimeCapture_Time() {
		return (EAttribute)timeCaptureEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimeCapture_TimeContent() {
		return (EAttribute)timeCaptureEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCrewIdentification() {
		return crewIdentificationEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCrewIdentification_Identifier() {
		return (EReference)crewIdentificationEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRegattaKey() {
		return regattaKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegattaKey_RegattaId() {
		return (EAttribute)regattaKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegattaKey_Year() {
		return (EAttribute)regattaKeyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegattaKey_Month() {
		return (EAttribute)regattaKeyEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRegattaKey_Day() {
		return (EAttribute)regattaKeyEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRegattaKey__IsFullySpecified() {
		return regattaKeyEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRegattaKey__GetId() {
		return regattaKeyEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getRegattaKey__ToRegattaNameString() {
		return regattaKeyEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRaceCourseKey() {
		return raceCourseKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRaceCourseKey_RaceCourseId() {
		return (EAttribute)raceCourseKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingMilestoneKey() {
		return timingMilestoneKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingMilestoneKey_MilestoneId() {
		return (EAttribute)timingMilestoneKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimingStationKey() {
		return timingStationKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimingStationKey_VersionId() {
		return (EAttribute)timingStationKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimedRaceKey() {
		return timedRaceKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimedRaceKey_EventId() {
		return (EAttribute)timedRaceKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimedRaceKey_StageId() {
		return (EAttribute)timedRaceKeyEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimedRaceKey_RaceId() {
		return (EAttribute)timedRaceKeyEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTimedRacingCrewKey() {
		return timedRacingCrewKeyEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTimedRacingCrewKey_LaneOrBowNumber() {
		return (EAttribute)timedRacingCrewKeyEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResultsException() {
		return resultsExceptionEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResultsException_Message() {
		return (EAttribute)resultsExceptionEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResultsException_Severity() {
		return (EAttribute)resultsExceptionEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getResultsException_TimedRacingCrew() {
		return (EReference)resultsExceptionEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPenaltyAssessment() {
		return penaltyAssessmentEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPenaltyAssessment_Type() {
		return (EAttribute)penaltyAssessmentEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPenaltyAssessment_Name() {
		return (EAttribute)penaltyAssessmentEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPenaltyAssessment_Code() {
		return (EAttribute)penaltyAssessmentEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPenaltyAssessment_Description() {
		return (EAttribute)penaltyAssessmentEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPenaltyAssessment_Assessment() {
		return (EAttribute)penaltyAssessmentEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getResultsVersion() {
		return resultsVersionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getMilestonePosition() {
		return milestonePositionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getTimeContent() {
		return timeContentEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getCaptureStatus() {
		return captureStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getPublishStatus() {
		return publishStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getRaceStatus() {
		return raceStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getEligibilityStatus() {
		return eligibilityStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getTimingStatus() {
		return timingStatusEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getShellType() {
		return shellTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getTimingMethod() {
		return timingMethodEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSeverity() {
		return severityEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getPenaltyType() {
		return penaltyTypeEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EDataType getLocalDate() {
		return localDateEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EDataType getLocalTime() {
		return localTimeEDataType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingDataInterchangeFactory getTimingDataInterchangeFactory() {
		return (TimingDataInterchangeFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		timingRegattaEClass = createEClass(TIMING_REGATTA);
		createEReference(timingRegattaEClass, TIMING_REGATTA__TIMING_STATION);
		createEReference(timingRegattaEClass, TIMING_REGATTA__TIMING_RACE);
		createEReference(timingRegattaEClass, TIMING_REGATTA__PENALTY);
		createEAttribute(timingRegattaEClass, TIMING_REGATTA__REGATTA_ID);
		createEAttribute(timingRegattaEClass, TIMING_REGATTA__DAY);
		createEAttribute(timingRegattaEClass, TIMING_REGATTA__MONTH);
		createEAttribute(timingRegattaEClass, TIMING_REGATTA__YEAR);
		createEAttribute(timingRegattaEClass, TIMING_REGATTA__SHORT_NAME);

		timingStationEClass = createEClass(TIMING_STATION);
		createEAttribute(timingStationEClass, TIMING_STATION__ID);
		createEReference(timingStationEClass, TIMING_STATION__CROSSING);
		createEAttribute(timingStationEClass, TIMING_STATION__NAME);
		createEAttribute(timingStationEClass, TIMING_STATION__RACE_COURSE_ID);
		createEAttribute(timingStationEClass, TIMING_STATION__MILESTONE_ID);
		createEAttribute(timingStationEClass, TIMING_STATION__VERSION_ID);
		createEAttribute(timingStationEClass, TIMING_STATION__POSITION);
		createEAttribute(timingStationEClass, TIMING_STATION__PROGRESS_DISTANCE);
		createEReference(timingStationEClass, TIMING_STATION__TIMING_REGATTA);

		timingRaceEClass = createEClass(TIMING_RACE);
		createEAttribute(timingRaceEClass, TIMING_RACE__ID);
		createEReference(timingRaceEClass, TIMING_RACE__TIMING_RACING_CREW);
		createEAttribute(timingRaceEClass, TIMING_RACE__EVENT_ID);
		createEAttribute(timingRaceEClass, TIMING_RACE__STAGE_ID);
		createEAttribute(timingRaceEClass, TIMING_RACE__RACE_ID);
		createEAttribute(timingRaceEClass, TIMING_RACE__NAME);
		createEAttribute(timingRaceEClass, TIMING_RACE__RACE_NUMBER);
		createEAttribute(timingRaceEClass, TIMING_RACE__PROGRESSION_RULE);
		createEAttribute(timingRaceEClass, TIMING_RACE__WINNING_TIME);
		createEAttribute(timingRaceEClass, TIMING_RACE__TIMING_METHOD);
		createEAttribute(timingRaceEClass, TIMING_RACE__STATUS);
		createEAttribute(timingRaceEClass, TIMING_RACE__SHELL_TYPE);
		createEAttribute(timingRaceEClass, TIMING_RACE__SCHEDULED_DATE);
		createEAttribute(timingRaceEClass, TIMING_RACE__SCHEDULED_TIME);
		createEReference(timingRaceEClass, TIMING_RACE__TIMING_REGATTA);

		timingRacingCrewEClass = createEClass(TIMING_RACING_CREW);
		createEReference(timingRacingCrewEClass, TIMING_RACING_CREW__EXCEPTION);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__BOW_OR_LANE_NUMBER);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__NAME);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__STATUS_ID);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__STROKE_NAME);
		createEReference(timingRacingCrewEClass, TIMING_RACING_CREW__TIMING_RACE);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__COMMENTS);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__TIMING_STATUS);
		createEAttribute(timingRacingCrewEClass, TIMING_RACING_CREW__ELIGIBILITY_STATUS);
		createEReference(timingRacingCrewEClass, TIMING_RACING_CREW__CROSSING);
		createEReference(timingRacingCrewEClass, TIMING_RACING_CREW__PENALTY);

		crossingEClass = createEClass(CROSSING);
		createEReference(crossingEClass, CROSSING__IDENTIFICATION);
		createEReference(crossingEClass, CROSSING__TIME_CAPTURE);
		createEAttribute(crossingEClass, CROSSING__CAPTURE_STATUS);
		createEAttribute(crossingEClass, CROSSING__PUBLISH_STATUS);
		createEAttribute(crossingEClass, CROSSING__LAST_MODIFIED_DATE);
		createEAttribute(crossingEClass, CROSSING__LAST_MODIFIED_TIME);

		crewIdentifierEClass = createEClass(CREW_IDENTIFIER);
		createEAttribute(crewIdentifierEClass, CREW_IDENTIFIER__ID);
		createEOperation(crewIdentifierEClass, CREW_IDENTIFIER___RESOLVE_RACING_CREW);

		raceCrewIdentifierEClass = createEClass(RACE_CREW_IDENTIFIER);
		createEReference(raceCrewIdentifierEClass, RACE_CREW_IDENTIFIER__RACE_KEY);

		regattaCrewIdentifierEClass = createEClass(REGATTA_CREW_IDENTIFIER);
		createEReference(regattaCrewIdentifierEClass, REGATTA_CREW_IDENTIFIER__REGATTA_KEY);

		observationEClass = createEClass(OBSERVATION);
		createEAttribute(observationEClass, OBSERVATION__CREATED);
		createEAttribute(observationEClass, OBSERVATION__COMMENT);

		timeCaptureEClass = createEClass(TIME_CAPTURE);
		createEAttribute(timeCaptureEClass, TIME_CAPTURE__TIME);
		createEAttribute(timeCaptureEClass, TIME_CAPTURE__TIME_CONTENT);

		crewIdentificationEClass = createEClass(CREW_IDENTIFICATION);
		createEReference(crewIdentificationEClass, CREW_IDENTIFICATION__IDENTIFIER);

		regattaKeyEClass = createEClass(REGATTA_KEY);
		createEAttribute(regattaKeyEClass, REGATTA_KEY__REGATTA_ID);
		createEAttribute(regattaKeyEClass, REGATTA_KEY__YEAR);
		createEAttribute(regattaKeyEClass, REGATTA_KEY__MONTH);
		createEAttribute(regattaKeyEClass, REGATTA_KEY__DAY);
		createEOperation(regattaKeyEClass, REGATTA_KEY___IS_FULLY_SPECIFIED);
		createEOperation(regattaKeyEClass, REGATTA_KEY___GET_ID);
		createEOperation(regattaKeyEClass, REGATTA_KEY___TO_REGATTA_NAME_STRING);

		raceCourseKeyEClass = createEClass(RACE_COURSE_KEY);
		createEAttribute(raceCourseKeyEClass, RACE_COURSE_KEY__RACE_COURSE_ID);

		timingMilestoneKeyEClass = createEClass(TIMING_MILESTONE_KEY);
		createEAttribute(timingMilestoneKeyEClass, TIMING_MILESTONE_KEY__MILESTONE_ID);

		timingStationKeyEClass = createEClass(TIMING_STATION_KEY);
		createEAttribute(timingStationKeyEClass, TIMING_STATION_KEY__VERSION_ID);

		timedRaceKeyEClass = createEClass(TIMED_RACE_KEY);
		createEAttribute(timedRaceKeyEClass, TIMED_RACE_KEY__EVENT_ID);
		createEAttribute(timedRaceKeyEClass, TIMED_RACE_KEY__STAGE_ID);
		createEAttribute(timedRaceKeyEClass, TIMED_RACE_KEY__RACE_ID);

		timedRacingCrewKeyEClass = createEClass(TIMED_RACING_CREW_KEY);
		createEAttribute(timedRacingCrewKeyEClass, TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER);

		resultsExceptionEClass = createEClass(RESULTS_EXCEPTION);
		createEAttribute(resultsExceptionEClass, RESULTS_EXCEPTION__MESSAGE);
		createEAttribute(resultsExceptionEClass, RESULTS_EXCEPTION__SEVERITY);
		createEReference(resultsExceptionEClass, RESULTS_EXCEPTION__TIMED_RACING_CREW);

		penaltyAssessmentEClass = createEClass(PENALTY_ASSESSMENT);
		createEAttribute(penaltyAssessmentEClass, PENALTY_ASSESSMENT__TYPE);
		createEAttribute(penaltyAssessmentEClass, PENALTY_ASSESSMENT__NAME);
		createEAttribute(penaltyAssessmentEClass, PENALTY_ASSESSMENT__CODE);
		createEAttribute(penaltyAssessmentEClass, PENALTY_ASSESSMENT__DESCRIPTION);
		createEAttribute(penaltyAssessmentEClass, PENALTY_ASSESSMENT__ASSESSMENT);

		// Create enums
		resultsVersionEEnum = createEEnum(RESULTS_VERSION);
		milestonePositionEEnum = createEEnum(MILESTONE_POSITION);
		timeContentEEnum = createEEnum(TIME_CONTENT);
		captureStatusEEnum = createEEnum(CAPTURE_STATUS);
		publishStatusEEnum = createEEnum(PUBLISH_STATUS);
		raceStatusEEnum = createEEnum(RACE_STATUS);
		eligibilityStatusEEnum = createEEnum(ELIGIBILITY_STATUS);
		timingStatusEEnum = createEEnum(TIMING_STATUS);
		shellTypeEEnum = createEEnum(SHELL_TYPE);
		timingMethodEEnum = createEEnum(TIMING_METHOD);
		severityEEnum = createEEnum(SEVERITY);
		penaltyTypeEEnum = createEEnum(PENALTY_TYPE);

		// Create data types
		localDateEDataType = createEDataType(LOCAL_DATE);
		localTimeEDataType = createEDataType(LOCAL_TIME);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		raceCrewIdentifierEClass.getESuperTypes().add(this.getCrewIdentifier());
		regattaCrewIdentifierEClass.getESuperTypes().add(this.getCrewIdentifier());
		timeCaptureEClass.getESuperTypes().add(this.getObservation());
		crewIdentificationEClass.getESuperTypes().add(this.getObservation());
		raceCourseKeyEClass.getESuperTypes().add(this.getRegattaKey());
		timingMilestoneKeyEClass.getESuperTypes().add(this.getRaceCourseKey());
		timingStationKeyEClass.getESuperTypes().add(this.getTimingMilestoneKey());
		timedRaceKeyEClass.getESuperTypes().add(this.getRegattaKey());
		timedRacingCrewKeyEClass.getESuperTypes().add(this.getTimedRaceKey());

		// Initialize classes, features, and operations; add parameters
		initEClass(timingRegattaEClass, TimingRegatta.class, "TimingRegatta", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTimingRegatta_TimingStation(), this.getTimingStation(), this.getTimingStation_TimingRegatta(), "timingStation", null, 0, -1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRegatta_TimingRace(), this.getTimingRace(), this.getTimingRace_TimingRegatta(), "timingRace", null, 0, -1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		getTimingRegatta_TimingRace().getEKeys().add(this.getTimingRace_EventId());
		getTimingRegatta_TimingRace().getEKeys().add(this.getTimingRace_RaceId());
		getTimingRegatta_TimingRace().getEKeys().add(this.getTimingRace_StageId());
		initEReference(getTimingRegatta_Penalty(), this.getPenaltyAssessment(), null, "penalty", null, 0, -1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRegatta_RegattaId(), ecorePackage.getEString(), "regattaId", null, 0, 1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRegatta_Day(), ecorePackage.getEInt(), "day", null, 0, 1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRegatta_Month(), ecorePackage.getEInt(), "month", null, 0, 1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRegatta_Year(), ecorePackage.getEInt(), "year", null, 0, 1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRegatta_ShortName(), ecorePackage.getEString(), "shortName", null, 0, 1, TimingRegatta.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timingStationEClass, TimingStation.class, "TimingStation", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimingStation_Id(), ecorePackage.getEString(), "id", null, 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingStation_Crossing(), this.getCrossing(), null, "crossing", null, 0, -1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_Name(), ecorePackage.getEString(), "name", null, 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_RaceCourseId(), ecorePackage.getEString(), "raceCourseId", null, 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_MilestoneId(), ecorePackage.getEString(), "milestoneId", null, 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_VersionId(), this.getResultsVersion(), "versionId", "Primary", 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_Position(), this.getMilestonePosition(), "position", "start", 1, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingStation_ProgressDistance(), ecorePackage.getEDouble(), "progressDistance", "0.0", 1, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingStation_TimingRegatta(), this.getTimingRegatta(), this.getTimingRegatta_TimingStation(), "timingRegatta", null, 0, 1, TimingStation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timingRaceEClass, TimingRace.class, "TimingRace", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimingRace_Id(), ecorePackage.getEString(), "id", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRace_TimingRacingCrew(), this.getTimingRacingCrew(), this.getTimingRacingCrew_TimingRace(), "timingRacingCrew", null, 0, -1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		getTimingRace_TimingRacingCrew().getEKeys().add(this.getTimingRacingCrew_BowOrLaneNumber());
		initEAttribute(getTimingRace_EventId(), ecorePackage.getEString(), "eventId", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_StageId(), ecorePackage.getEString(), "stageId", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_RaceId(), ecorePackage.getEString(), "raceId", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_Name(), ecorePackage.getEString(), "name", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_RaceNumber(), ecorePackage.getEString(), "raceNumber", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_ProgressionRule(), ecorePackage.getEString(), "progressionRule", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_WinningTime(), ecorePackage.getELong(), "winningTime", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_TimingMethod(), this.getTimingMethod(), "timingMethod", null, 1, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_Status(), this.getRaceStatus(), "status", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_ShellType(), this.getShellType(), "shellType", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_ScheduledDate(), this.getLocalDate(), "scheduledDate", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRace_ScheduledTime(), this.getLocalTime(), "scheduledTime", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRace_TimingRegatta(), this.getTimingRegatta(), this.getTimingRegatta_TimingRace(), "timingRegatta", null, 0, 1, TimingRace.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timingRacingCrewEClass, TimingRacingCrew.class, "TimingRacingCrew", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTimingRacingCrew_Exception(), this.getResultsException(), this.getResultsException_TimedRacingCrew(), "exception", null, 0, -1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_BowOrLaneNumber(), ecorePackage.getEInt(), "bowOrLaneNumber", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_Name(), ecorePackage.getEString(), "name", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_StatusId(), ecorePackage.getEString(), "statusId", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_StrokeName(), ecorePackage.getEString(), "strokeName", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRacingCrew_TimingRace(), this.getTimingRace(), this.getTimingRace_TimingRacingCrew(), "timingRace", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_Comments(), ecorePackage.getEString(), "comments", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_TimingStatus(), this.getTimingStatus(), "timingStatus", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimingRacingCrew_EligibilityStatus(), this.getEligibilityStatus(), "eligibilityStatus", "eligible", 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRacingCrew_Crossing(), this.getCrossing(), null, "crossing", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTimingRacingCrew_Penalty(), this.getPenaltyAssessment(), null, "penalty", null, 0, 1, TimingRacingCrew.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(crossingEClass, Crossing.class, "Crossing", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCrossing_Identification(), this.getCrewIdentification(), null, "identification", null, 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCrossing_TimeCapture(), this.getTimeCapture(), null, "timeCapture", null, 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCrossing_CaptureStatus(), this.getCaptureStatus(), "captureStatus", "expected", 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCrossing_PublishStatus(), this.getPublishStatus(), "publishStatus", "unpublished", 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCrossing_LastModifiedDate(), this.getLocalDate(), "lastModifiedDate", null, 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCrossing_LastModifiedTime(), this.getLocalTime(), "lastModifiedTime", null, 0, 1, Crossing.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(crewIdentifierEClass, CrewIdentifier.class, "CrewIdentifier", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCrewIdentifier_Id(), ecorePackage.getEInt(), "id", "0", 0, 1, CrewIdentifier.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getCrewIdentifier__ResolveRacingCrew(), this.getTimingRacingCrew(), "resolveRacingCrew", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(raceCrewIdentifierEClass, RaceCrewIdentifier.class, "RaceCrewIdentifier", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRaceCrewIdentifier_RaceKey(), this.getTimedRaceKey(), null, "raceKey", null, 0, 1, RaceCrewIdentifier.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(regattaCrewIdentifierEClass, RegattaCrewIdentifier.class, "RegattaCrewIdentifier", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRegattaCrewIdentifier_RegattaKey(), this.getRegattaKey(), null, "regattaKey", null, 0, 1, RegattaCrewIdentifier.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(observationEClass, Observation.class, "Observation", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getObservation_Created(), ecorePackage.getEDate(), "created", null, 0, 1, Observation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getObservation_Comment(), ecorePackage.getEString(), "comment", null, 0, 1, Observation.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timeCaptureEClass, TimeCapture.class, "TimeCapture", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimeCapture_Time(), ecorePackage.getELong(), "time", "0", 0, 1, TimeCapture.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimeCapture_TimeContent(), this.getTimeContent(), "timeContent", "timeOfDay", 0, 1, TimeCapture.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(crewIdentificationEClass, CrewIdentification.class, "CrewIdentification", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getCrewIdentification_Identifier(), this.getCrewIdentifier(), null, "identifier", null, 0, 1, CrewIdentification.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(regattaKeyEClass, RegattaKey.class, "RegattaKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRegattaKey_RegattaId(), ecorePackage.getEString(), "regattaId", null, 0, 1, RegattaKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegattaKey_Year(), ecorePackage.getEInt(), "year", null, 0, 1, RegattaKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegattaKey_Month(), ecorePackage.getEInt(), "month", null, 0, 1, RegattaKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRegattaKey_Day(), ecorePackage.getEInt(), "day", null, 0, 1, RegattaKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEOperation(getRegattaKey__IsFullySpecified(), ecorePackage.getEBoolean(), "isFullySpecified", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getRegattaKey__GetId(), ecorePackage.getEString(), "getId", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEOperation(getRegattaKey__ToRegattaNameString(), ecorePackage.getEString(), "toRegattaNameString", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(raceCourseKeyEClass, RaceCourseKey.class, "RaceCourseKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRaceCourseKey_RaceCourseId(), ecorePackage.getEString(), "raceCourseId", null, 0, 1, RaceCourseKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timingMilestoneKeyEClass, TimingMilestoneKey.class, "TimingMilestoneKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimingMilestoneKey_MilestoneId(), ecorePackage.getEString(), "milestoneId", null, 0, 1, TimingMilestoneKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timingStationKeyEClass, TimingStationKey.class, "TimingStationKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimingStationKey_VersionId(), this.getResultsVersion(), "versionId", "Primary", 0, 1, TimingStationKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timedRaceKeyEClass, TimedRaceKey.class, "TimedRaceKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimedRaceKey_EventId(), ecorePackage.getEString(), "eventId", null, 0, 1, TimedRaceKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimedRaceKey_StageId(), ecorePackage.getEString(), "stageId", null, 0, 1, TimedRaceKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTimedRaceKey_RaceId(), ecorePackage.getEString(), "raceId", null, 0, 1, TimedRaceKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(timedRacingCrewKeyEClass, TimedRacingCrewKey.class, "TimedRacingCrewKey", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTimedRacingCrewKey_LaneOrBowNumber(), ecorePackage.getEInt(), "laneOrBowNumber", "0", 0, 1, TimedRacingCrewKey.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(resultsExceptionEClass, ResultsException.class, "ResultsException", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getResultsException_Message(), ecorePackage.getEString(), "message", null, 0, 1, ResultsException.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResultsException_Severity(), this.getSeverity(), "severity", "OK", 0, 1, ResultsException.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, !IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResultsException_TimedRacingCrew(), this.getTimingRacingCrew(), this.getTimingRacingCrew_Exception(), "timedRacingCrew", null, 0, 1, ResultsException.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(penaltyAssessmentEClass, PenaltyAssessment.class, "PenaltyAssessment", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPenaltyAssessment_Type(), this.getPenaltyType(), "type", null, 0, 1, PenaltyAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPenaltyAssessment_Name(), ecorePackage.getEString(), "name", null, 0, 1, PenaltyAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPenaltyAssessment_Code(), ecorePackage.getEString(), "code", null, 0, 1, PenaltyAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPenaltyAssessment_Description(), ecorePackage.getEString(), "description", null, 0, 1, PenaltyAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPenaltyAssessment_Assessment(), ecorePackage.getEInt(), "assessment", "0", 0, 1, PenaltyAssessment.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(resultsVersionEEnum, ResultsVersion.class, "ResultsVersion");
		addEEnumLiteral(resultsVersionEEnum, ResultsVersion.PRIMARY);
		addEEnumLiteral(resultsVersionEEnum, ResultsVersion.FIRST_BACKUP);
		addEEnumLiteral(resultsVersionEEnum, ResultsVersion.SECOND_BACKUP);
		addEEnumLiteral(resultsVersionEEnum, ResultsVersion.CHECKED);

		initEEnum(milestonePositionEEnum, MilestonePosition.class, "MilestonePosition");
		addEEnumLiteral(milestonePositionEEnum, MilestonePosition.START);
		addEEnumLiteral(milestonePositionEEnum, MilestonePosition.MIDCOURSE);
		addEEnumLiteral(milestonePositionEEnum, MilestonePosition.FINISH);

		initEEnum(timeContentEEnum, TimeContent.class, "TimeContent");
		addEEnumLiteral(timeContentEEnum, TimeContent.TIME_OF_DAY);
		addEEnumLiteral(timeContentEEnum, TimeContent.SPLIT_INTERVAL);
		addEEnumLiteral(timeContentEEnum, TimeContent.ELAPSED);

		initEEnum(captureStatusEEnum, CaptureStatus.class, "CaptureStatus");
		addEEnumLiteral(captureStatusEEnum, CaptureStatus.EXPECTED);
		addEEnumLiteral(captureStatusEEnum, CaptureStatus.CAPTURED);
		addEEnumLiteral(captureStatusEEnum, CaptureStatus.UNTIMED);
		addEEnumLiteral(captureStatusEEnum, CaptureStatus.UNIDENTIFIED);
		addEEnumLiteral(captureStatusEEnum, CaptureStatus.DID_NOT_START);

		initEEnum(publishStatusEEnum, PublishStatus.class, "PublishStatus");
		addEEnumLiteral(publishStatusEEnum, PublishStatus.UNPUBLISHED);
		addEEnumLiteral(publishStatusEEnum, PublishStatus.PROVISIONAL);
		addEEnumLiteral(publishStatusEEnum, PublishStatus.OFFICIAL);

		initEEnum(raceStatusEEnum, RaceStatus.class, "RaceStatus");
		addEEnumLiteral(raceStatusEEnum, RaceStatus.OFFICIAL);
		addEEnumLiteral(raceStatusEEnum, RaceStatus.PROTESTED);
		addEEnumLiteral(raceStatusEEnum, RaceStatus.PRELIMINARY);
		addEEnumLiteral(raceStatusEEnum, RaceStatus.SCRATCHED);

		initEEnum(eligibilityStatusEEnum, EligibilityStatus.class, "EligibilityStatus");
		addEEnumLiteral(eligibilityStatusEEnum, EligibilityStatus.ELIGIBLE);
		addEEnumLiteral(eligibilityStatusEEnum, EligibilityStatus.SCRATCHED);
		addEEnumLiteral(eligibilityStatusEEnum, EligibilityStatus.DISQUALIFIED);
		addEEnumLiteral(eligibilityStatusEEnum, EligibilityStatus.EXHIBITION);
		addEEnumLiteral(eligibilityStatusEEnum, EligibilityStatus.EXCLUDED);

		initEEnum(timingStatusEEnum, TimingStatus.class, "TimingStatus");
		addEEnumLiteral(timingStatusEEnum, TimingStatus.STARTED);
		addEEnumLiteral(timingStatusEEnum, TimingStatus.FINISHED);
		addEEnumLiteral(timingStatusEEnum, TimingStatus.DID_NOT_FINISH);
		addEEnumLiteral(timingStatusEEnum, TimingStatus.DID_NOT_START);

		initEEnum(shellTypeEEnum, ShellType.class, "ShellType");
		addEEnumLiteral(shellTypeEEnum, ShellType.SINGLE);
		addEEnumLiteral(shellTypeEEnum, ShellType.PAIR_WITH_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.PAIR_WITHOUT_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.DOUBLE);
		addEEnumLiteral(shellTypeEEnum, ShellType.FOUR_WITH_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.FOUR_WITHOUT_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.QUAD_WITH_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.QUAD_WITHOUT_COXSWAIN);
		addEEnumLiteral(shellTypeEEnum, ShellType.EIGHT);
		addEEnumLiteral(shellTypeEEnum, ShellType.OCTUPLE);

		initEEnum(timingMethodEEnum, TimingMethod.class, "TimingMethod");
		addEEnumLiteral(timingMethodEEnum, TimingMethod.SPLIT_FINISH);
		addEEnumLiteral(timingMethodEEnum, TimingMethod.STAGGERED_START);
		addEEnumLiteral(timingMethodEEnum, TimingMethod.EVEN_START);

		initEEnum(severityEEnum, Severity.class, "Severity");
		addEEnumLiteral(severityEEnum, Severity.OK);
		addEEnumLiteral(severityEEnum, Severity.INFO);
		addEEnumLiteral(severityEEnum, Severity.WARNING);
		addEEnumLiteral(severityEEnum, Severity.ERROR);

		initEEnum(penaltyTypeEEnum, PenaltyType.class, "PenaltyType");
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.BUOY_VIOLATION);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.BRIDGE_ARCH);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.NON_YIELD);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.POOR_CROSSING);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.TRAVEL_LANE);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.DISREGARD_FOR_SAFETY);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.UNSPORTSMANLIKE_CONDUCT);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.SEVERE_COLLISION);
		addEEnumLiteral(penaltyTypeEEnum, PenaltyType.START_ORDER);

		// Initialize data types
		initEDataType(localDateEDataType, LocalDate.class, "LocalDate", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);
		initEDataType(localTimeEDataType, LocalTime.class, "LocalTime", IS_SERIALIZABLE, !IS_GENERATED_INSTANCE_CLASS);

		// Create resource
		createResource(eNS_URI);
	}

} //TimingDataInterchangePackageImpl
