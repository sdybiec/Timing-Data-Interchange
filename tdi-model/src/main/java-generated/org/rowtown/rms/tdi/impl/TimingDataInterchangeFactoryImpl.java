/**
 */
package org.rowtown.rms.tdi.impl;

import java.time.LocalDate;
import java.time.LocalTime;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import org.rowtown.rms.tdi.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class TimingDataInterchangeFactoryImpl extends EFactoryImpl implements TimingDataInterchangeFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static TimingDataInterchangeFactory init() {
		try {
			TimingDataInterchangeFactory theTimingDataInterchangeFactory = (TimingDataInterchangeFactory)EPackage.Registry.INSTANCE.getEFactory(TimingDataInterchangePackage.eNS_URI);
			if (theTimingDataInterchangeFactory != null) {
				return theTimingDataInterchangeFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new TimingDataInterchangeFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimingDataInterchangeFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case TimingDataInterchangePackage.TIMING_REGATTA: return createTimingRegatta();
			case TimingDataInterchangePackage.TIMING_STATION: return createTimingStation();
			case TimingDataInterchangePackage.TIMING_RACE: return createTimingRace();
			case TimingDataInterchangePackage.TIMING_RACING_CREW: return createTimingRacingCrew();
			case TimingDataInterchangePackage.CROSSING: return createCrossing();
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER: return createRaceCrewIdentifier();
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER: return createRegattaCrewIdentifier();
			case TimingDataInterchangePackage.TIME_CAPTURE: return createTimeCapture();
			case TimingDataInterchangePackage.CREW_IDENTIFICATION: return createCrewIdentification();
			case TimingDataInterchangePackage.REGATTA_KEY: return createRegattaKey();
			case TimingDataInterchangePackage.RACE_COURSE_KEY: return createRaceCourseKey();
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY: return createTimingMilestoneKey();
			case TimingDataInterchangePackage.TIMING_STATION_KEY: return createTimingStationKey();
			case TimingDataInterchangePackage.TIMED_RACE_KEY: return createTimedRaceKey();
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY: return createTimedRacingCrewKey();
			case TimingDataInterchangePackage.RESULTS_EXCEPTION: return createResultsException();
			case TimingDataInterchangePackage.PENALTY_ASSESSMENT: return createPenaltyAssessment();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case TimingDataInterchangePackage.RESULTS_VERSION:
				return createResultsVersionFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.MILESTONE_POSITION:
				return createMilestonePositionFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.TIME_CONTENT:
				return createTimeContentFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.CAPTURE_STATUS:
				return createCaptureStatusFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.PUBLISH_STATUS:
				return createPublishStatusFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.RACE_STATUS:
				return createRaceStatusFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.ELIGIBILITY_STATUS:
				return createEligibilityStatusFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.TIMING_STATUS:
				return createTimingStatusFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.SHELL_TYPE:
				return createShellTypeFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.TIMING_METHOD:
				return createTimingMethodFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.SEVERITY:
				return createSeverityFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.PENALTY_TYPE:
				return createPenaltyTypeFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.LOCAL_DATE:
				return createLocalDateFromString(eDataType, initialValue);
			case TimingDataInterchangePackage.LOCAL_TIME:
				return createLocalTimeFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case TimingDataInterchangePackage.RESULTS_VERSION:
				return convertResultsVersionToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.MILESTONE_POSITION:
				return convertMilestonePositionToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.TIME_CONTENT:
				return convertTimeContentToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.CAPTURE_STATUS:
				return convertCaptureStatusToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.PUBLISH_STATUS:
				return convertPublishStatusToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.RACE_STATUS:
				return convertRaceStatusToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.ELIGIBILITY_STATUS:
				return convertEligibilityStatusToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.TIMING_STATUS:
				return convertTimingStatusToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.SHELL_TYPE:
				return convertShellTypeToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.TIMING_METHOD:
				return convertTimingMethodToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.SEVERITY:
				return convertSeverityToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.PENALTY_TYPE:
				return convertPenaltyTypeToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.LOCAL_DATE:
				return convertLocalDateToString(eDataType, instanceValue);
			case TimingDataInterchangePackage.LOCAL_TIME:
				return convertLocalTimeToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRegatta createTimingRegatta() {
		TimingRegattaImpl timingRegatta = new TimingRegattaImpl();
		return timingRegatta;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingStation createTimingStation() {
		TimingStationImpl timingStation = new TimingStationImpl();
		return timingStation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRace createTimingRace() {
		TimingRaceImpl timingRace = new TimingRaceImpl();
		return timingRace;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRacingCrew createTimingRacingCrew() {
		TimingRacingCrewImpl timingRacingCrew = new TimingRacingCrewImpl();
		return timingRacingCrew;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Crossing createCrossing() {
		CrossingImpl crossing = new CrossingImpl();
		return crossing;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RaceCrewIdentifier createRaceCrewIdentifier() {
		RaceCrewIdentifierImpl raceCrewIdentifier = new RaceCrewIdentifierImpl();
		return raceCrewIdentifier;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RegattaCrewIdentifier createRegattaCrewIdentifier() {
		RegattaCrewIdentifierImpl regattaCrewIdentifier = new RegattaCrewIdentifierImpl();
		return regattaCrewIdentifier;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimeCapture createTimeCapture() {
		TimeCaptureImpl timeCapture = new TimeCaptureImpl();
		return timeCapture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CrewIdentification createCrewIdentification() {
		CrewIdentificationImpl crewIdentification = new CrewIdentificationImpl();
		return crewIdentification;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RegattaKey createRegattaKey() {
		RegattaKeyImpl regattaKey = new RegattaKeyImpl();
		return regattaKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RaceCourseKey createRaceCourseKey() {
		RaceCourseKeyImpl raceCourseKey = new RaceCourseKeyImpl();
		return raceCourseKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingMilestoneKey createTimingMilestoneKey() {
		TimingMilestoneKeyImpl timingMilestoneKey = new TimingMilestoneKeyImpl();
		return timingMilestoneKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingStationKey createTimingStationKey() {
		TimingStationKeyImpl timingStationKey = new TimingStationKeyImpl();
		return timingStationKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimedRaceKey createTimedRaceKey() {
		TimedRaceKeyImpl timedRaceKey = new TimedRaceKeyImpl();
		return timedRaceKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimedRacingCrewKey createTimedRacingCrewKey() {
		TimedRacingCrewKeyImpl timedRacingCrewKey = new TimedRacingCrewKeyImpl();
		return timedRacingCrewKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResultsException createResultsException() {
		ResultsExceptionImpl resultsException = new ResultsExceptionImpl();
		return resultsException;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PenaltyAssessment createPenaltyAssessment() {
		PenaltyAssessmentImpl penaltyAssessment = new PenaltyAssessmentImpl();
		return penaltyAssessment;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResultsVersion createResultsVersionFromString(EDataType eDataType, String initialValue) {
		ResultsVersion result = ResultsVersion.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertResultsVersionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MilestonePosition createMilestonePositionFromString(EDataType eDataType, String initialValue) {
		MilestonePosition result = MilestonePosition.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertMilestonePositionToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimeContent createTimeContentFromString(EDataType eDataType, String initialValue) {
		TimeContent result = TimeContent.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertTimeContentToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CaptureStatus createCaptureStatusFromString(EDataType eDataType, String initialValue) {
		CaptureStatus result = CaptureStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCaptureStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PublishStatus createPublishStatusFromString(EDataType eDataType, String initialValue) {
		PublishStatus result = PublishStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertPublishStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RaceStatus createRaceStatusFromString(EDataType eDataType, String initialValue) {
		RaceStatus result = RaceStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertRaceStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EligibilityStatus createEligibilityStatusFromString(EDataType eDataType, String initialValue) {
		EligibilityStatus result = EligibilityStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertEligibilityStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimingStatus createTimingStatusFromString(EDataType eDataType, String initialValue) {
		TimingStatus result = TimingStatus.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertTimingStatusToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ShellType createShellTypeFromString(EDataType eDataType, String initialValue) {
		ShellType result = ShellType.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertShellTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimingMethod createTimingMethodFromString(EDataType eDataType, String initialValue) {
		TimingMethod result = TimingMethod.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertTimingMethodToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Severity createSeverityFromString(EDataType eDataType, String initialValue) {
		Severity result = Severity.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSeverityToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PenaltyType createPenaltyTypeFromString(EDataType eDataType, String initialValue) {
		PenaltyType result = PenaltyType.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertPenaltyTypeToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate createLocalDate(final String it) {
		return it == null || it.isEmpty() ? null : java.time.LocalDate.parse(it);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalDate createLocalDateFromString(EDataType eDataType, String initialValue) {
		return createLocalDate(initialValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertLocalDate(final LocalDate it) {
		return it == null ? null : it.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertLocalDateToString(EDataType eDataType, Object instanceValue) {
		return convertLocalDate((LocalDate)instanceValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalTime createLocalTime(final String it) {
		return it == null || it.isEmpty() ? null : java.time.LocalTime.parse(it);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public LocalTime createLocalTimeFromString(EDataType eDataType, String initialValue) {
		return createLocalTime(initialValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertLocalTime(final LocalTime it) {
		return it == null ? null : it.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertLocalTimeToString(EDataType eDataType, Object instanceValue) {
		return convertLocalTime((LocalTime)instanceValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingDataInterchangePackage getTimingDataInterchangePackage() {
		return (TimingDataInterchangePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static TimingDataInterchangePackage getPackage() {
		return TimingDataInterchangePackage.eINSTANCE;
	}

} //TimingDataInterchangeFactoryImpl
