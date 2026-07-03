/**
 */
package org.rowtown.rms.tdi.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

import org.rowtown.rms.tdi.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage
 * @generated
 */
public class TimingDataInterchangeAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static TimingDataInterchangePackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimingDataInterchangeAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = TimingDataInterchangePackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingDataInterchangeSwitch<Adapter> modelSwitch =
		new TimingDataInterchangeSwitch<Adapter>() {
			@Override
			public Adapter caseTimingRegatta(TimingRegatta object) {
				return createTimingRegattaAdapter();
			}
			@Override
			public Adapter caseTimingStation(TimingStation object) {
				return createTimingStationAdapter();
			}
			@Override
			public Adapter caseTimingRace(TimingRace object) {
				return createTimingRaceAdapter();
			}
			@Override
			public Adapter caseTimingRacingCrew(TimingRacingCrew object) {
				return createTimingRacingCrewAdapter();
			}
			@Override
			public Adapter caseCrossing(Crossing object) {
				return createCrossingAdapter();
			}
			@Override
			public Adapter caseCrewIdentifier(CrewIdentifier object) {
				return createCrewIdentifierAdapter();
			}
			@Override
			public Adapter caseRaceCrewIdentifier(RaceCrewIdentifier object) {
				return createRaceCrewIdentifierAdapter();
			}
			@Override
			public Adapter caseRegattaCrewIdentifier(RegattaCrewIdentifier object) {
				return createRegattaCrewIdentifierAdapter();
			}
			@Override
			public Adapter caseObservation(Observation object) {
				return createObservationAdapter();
			}
			@Override
			public Adapter caseTimeCapture(TimeCapture object) {
				return createTimeCaptureAdapter();
			}
			@Override
			public Adapter caseCrewIdentification(CrewIdentification object) {
				return createCrewIdentificationAdapter();
			}
			@Override
			public Adapter caseRegattaKey(RegattaKey object) {
				return createRegattaKeyAdapter();
			}
			@Override
			public Adapter caseRaceCourseKey(RaceCourseKey object) {
				return createRaceCourseKeyAdapter();
			}
			@Override
			public Adapter caseTimingMilestoneKey(TimingMilestoneKey object) {
				return createTimingMilestoneKeyAdapter();
			}
			@Override
			public Adapter caseTimingStationKey(TimingStationKey object) {
				return createTimingStationKeyAdapter();
			}
			@Override
			public Adapter caseTimedRaceKey(TimedRaceKey object) {
				return createTimedRaceKeyAdapter();
			}
			@Override
			public Adapter caseTimedRacingCrewKey(TimedRacingCrewKey object) {
				return createTimedRacingCrewKeyAdapter();
			}
			@Override
			public Adapter caseResultsException(ResultsException object) {
				return createResultsExceptionAdapter();
			}
			@Override
			public Adapter casePenaltyAssessment(PenaltyAssessment object) {
				return createPenaltyAssessmentAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingRegatta
	 * @generated
	 */
	public Adapter createTimingRegattaAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingStation <em>Timing Station</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingStation
	 * @generated
	 */
	public Adapter createTimingStationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingRace
	 * @generated
	 */
	public Adapter createTimingRaceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingRacingCrew <em>Timing Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingRacingCrew
	 * @generated
	 */
	public Adapter createTimingRacingCrewAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.Crossing <em>Crossing</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.Crossing
	 * @generated
	 */
	public Adapter createCrossingAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.CrewIdentifier <em>Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.CrewIdentifier
	 * @generated
	 */
	public Adapter createCrewIdentifierAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.RaceCrewIdentifier <em>Race Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.RaceCrewIdentifier
	 * @generated
	 */
	public Adapter createRaceCrewIdentifierAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.RegattaCrewIdentifier <em>Regatta Crew Identifier</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.RegattaCrewIdentifier
	 * @generated
	 */
	public Adapter createRegattaCrewIdentifierAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.Observation <em>Observation</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.Observation
	 * @generated
	 */
	public Adapter createObservationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimeCapture <em>Time Capture</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimeCapture
	 * @generated
	 */
	public Adapter createTimeCaptureAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.CrewIdentification <em>Crew Identification</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.CrewIdentification
	 * @generated
	 */
	public Adapter createCrewIdentificationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.RegattaKey <em>Regatta Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.RegattaKey
	 * @generated
	 */
	public Adapter createRegattaKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.RaceCourseKey <em>Race Course Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.RaceCourseKey
	 * @generated
	 */
	public Adapter createRaceCourseKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingMilestoneKey <em>Timing Milestone Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingMilestoneKey
	 * @generated
	 */
	public Adapter createTimingMilestoneKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimingStationKey <em>Timing Station Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimingStationKey
	 * @generated
	 */
	public Adapter createTimingStationKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimedRaceKey <em>Timed Race Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimedRaceKey
	 * @generated
	 */
	public Adapter createTimedRaceKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.TimedRacingCrewKey <em>Timed Racing Crew Key</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.TimedRacingCrewKey
	 * @generated
	 */
	public Adapter createTimedRacingCrewKeyAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.ResultsException <em>Results Exception</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.ResultsException
	 * @generated
	 */
	public Adapter createResultsExceptionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link org.rowtown.rms.tdi.PenaltyAssessment <em>Penalty Assessment</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see org.rowtown.rms.tdi.PenaltyAssessment
	 * @generated
	 */
	public Adapter createPenaltyAssessmentAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //TimingDataInterchangeAdapterFactory
