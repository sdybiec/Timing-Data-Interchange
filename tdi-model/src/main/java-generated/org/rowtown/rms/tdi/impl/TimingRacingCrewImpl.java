/**
 */
package org.rowtown.rms.tdi.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

import org.rowtown.rms.tdi.Crossing;
import org.rowtown.rms.tdi.EligibilityStatus;
import org.rowtown.rms.tdi.PenaltyAssessment;
import org.rowtown.rms.tdi.ResultsException;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRacingCrew;
import org.rowtown.rms.tdi.TimingStatus;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Racing Crew</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getException <em>Exception</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getBowOrLaneNumber <em>Bow Or Lane Number</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getStatusId <em>Status Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getStrokeName <em>Stroke Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getTimingRace <em>Timing Race</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getComments <em>Comments</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getTimingStatus <em>Timing Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getEligibilityStatus <em>Eligibility Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getCrossing <em>Crossing</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRacingCrewImpl#getPenalty <em>Penalty</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingRacingCrewImpl extends MinimalEObjectImpl.Container implements TimingRacingCrew {
	/**
	 * The cached value of the '{@link #getException() <em>Exception</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getException()
	 * @generated
	 * @ordered
	 */
	protected EList<ResultsException> exception;

	/**
	 * The default value of the '{@link #getBowOrLaneNumber() <em>Bow Or Lane Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBowOrLaneNumber()
	 * @generated
	 * @ordered
	 */
	protected static final int BOW_OR_LANE_NUMBER_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getBowOrLaneNumber() <em>Bow Or Lane Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBowOrLaneNumber()
	 * @generated
	 * @ordered
	 */
	protected int bowOrLaneNumber = BOW_OR_LANE_NUMBER_EDEFAULT;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getStatusId() <em>Status Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatusId()
	 * @generated
	 * @ordered
	 */
	protected static final String STATUS_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getStatusId() <em>Status Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatusId()
	 * @generated
	 * @ordered
	 */
	protected String statusId = STATUS_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getStrokeName() <em>Stroke Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStrokeName()
	 * @generated
	 * @ordered
	 */
	protected static final String STROKE_NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getStrokeName() <em>Stroke Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStrokeName()
	 * @generated
	 * @ordered
	 */
	protected String strokeName = STROKE_NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getComments() <em>Comments</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComments()
	 * @generated
	 * @ordered
	 */
	protected static final String COMMENTS_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getComments() <em>Comments</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComments()
	 * @generated
	 * @ordered
	 */
	protected String comments = COMMENTS_EDEFAULT;

	/**
	 * The default value of the '{@link #getTimingStatus() <em>Timing Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingStatus()
	 * @generated
	 * @ordered
	 */
	protected static final TimingStatus TIMING_STATUS_EDEFAULT = TimingStatus.STARTED;

	/**
	 * The cached value of the '{@link #getTimingStatus() <em>Timing Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingStatus()
	 * @generated
	 * @ordered
	 */
	protected TimingStatus timingStatus = TIMING_STATUS_EDEFAULT;

	/**
	 * The default value of the '{@link #getEligibilityStatus() <em>Eligibility Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEligibilityStatus()
	 * @generated
	 * @ordered
	 */
	protected static final EligibilityStatus ELIGIBILITY_STATUS_EDEFAULT = EligibilityStatus.ELIGIBLE;

	/**
	 * The cached value of the '{@link #getEligibilityStatus() <em>Eligibility Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEligibilityStatus()
	 * @generated
	 * @ordered
	 */
	protected EligibilityStatus eligibilityStatus = ELIGIBILITY_STATUS_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCrossing() <em>Crossing</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCrossing()
	 * @generated
	 * @ordered
	 */
	protected Crossing crossing;

	/**
	 * The cached value of the '{@link #getPenalty() <em>Penalty</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPenalty()
	 * @generated
	 * @ordered
	 */
	protected PenaltyAssessment penalty;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingRacingCrewImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_RACING_CREW;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ResultsException> getException() {
		if (exception == null) {
			exception = new EObjectContainmentWithInverseEList<ResultsException>(ResultsException.class, this, TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION, TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW);
		}
		return exception;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getBowOrLaneNumber() {
		return bowOrLaneNumber;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBowOrLaneNumber(int newBowOrLaneNumber) {
		int oldBowOrLaneNumber = bowOrLaneNumber;
		bowOrLaneNumber = newBowOrLaneNumber;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__BOW_OR_LANE_NUMBER, oldBowOrLaneNumber, bowOrLaneNumber));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getStatusId() {
		return statusId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStatusId(String newStatusId) {
		String oldStatusId = statusId;
		statusId = newStatusId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__STATUS_ID, oldStatusId, statusId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getStrokeName() {
		return strokeName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStrokeName(String newStrokeName) {
		String oldStrokeName = strokeName;
		strokeName = newStrokeName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__STROKE_NAME, oldStrokeName, strokeName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRace getTimingRace() {
		if (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE) return null;
		return (TimingRace)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTimingRace(TimingRace newTimingRace, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newTimingRace, TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingRace(TimingRace newTimingRace) {
		if (newTimingRace != eInternalContainer() || (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE && newTimingRace != null)) {
			if (EcoreUtil.isAncestor(this, newTimingRace))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTimingRace != null)
				msgs = ((InternalEObject)newTimingRace).eInverseAdd(this, TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW, TimingRace.class, msgs);
			msgs = basicSetTimingRace(newTimingRace, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE, newTimingRace, newTimingRace));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getComments() {
		return comments;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setComments(String newComments) {
		String oldComments = comments;
		comments = newComments;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__COMMENTS, oldComments, comments));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingStatus getTimingStatus() {
		return timingStatus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingStatus(TimingStatus newTimingStatus) {
		TimingStatus oldTimingStatus = timingStatus;
		timingStatus = newTimingStatus == null ? TIMING_STATUS_EDEFAULT : newTimingStatus;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_STATUS, oldTimingStatus, timingStatus));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EligibilityStatus getEligibilityStatus() {
		return eligibilityStatus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEligibilityStatus(EligibilityStatus newEligibilityStatus) {
		EligibilityStatus oldEligibilityStatus = eligibilityStatus;
		eligibilityStatus = newEligibilityStatus == null ? ELIGIBILITY_STATUS_EDEFAULT : newEligibilityStatus;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__ELIGIBILITY_STATUS, oldEligibilityStatus, eligibilityStatus));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Crossing getCrossing() {
		if (crossing != null && crossing.eIsProxy()) {
			InternalEObject oldCrossing = (InternalEObject)crossing;
			crossing = (Crossing)eResolveProxy(oldCrossing);
			if (crossing != oldCrossing) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING, oldCrossing, crossing));
			}
		}
		return crossing;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Crossing basicGetCrossing() {
		return crossing;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCrossing(Crossing newCrossing) {
		Crossing oldCrossing = crossing;
		crossing = newCrossing;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING, oldCrossing, crossing));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PenaltyAssessment getPenalty() {
		if (penalty != null && penalty.eIsProxy()) {
			InternalEObject oldPenalty = (InternalEObject)penalty;
			penalty = (PenaltyAssessment)eResolveProxy(oldPenalty);
			if (penalty != oldPenalty) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY, oldPenalty, penalty));
			}
		}
		return penalty;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public PenaltyAssessment basicGetPenalty() {
		return penalty;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPenalty(PenaltyAssessment newPenalty) {
		PenaltyAssessment oldPenalty = penalty;
		penalty = newPenalty;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY, oldPenalty, penalty));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getException()).basicAdd(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetTimingRace((TimingRace)otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				return ((InternalEList<?>)getException()).basicRemove(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				return basicSetTimingRace(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				return eInternalContainer().eInverseRemove(this, TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW, TimingRace.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				return getException();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__BOW_OR_LANE_NUMBER:
				return getBowOrLaneNumber();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__NAME:
				return getName();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STATUS_ID:
				return getStatusId();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STROKE_NAME:
				return getStrokeName();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				return getTimingRace();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__COMMENTS:
				return getComments();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_STATUS:
				return getTimingStatus();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__ELIGIBILITY_STATUS:
				return getEligibilityStatus();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING:
				if (resolve) return getCrossing();
				return basicGetCrossing();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY:
				if (resolve) return getPenalty();
				return basicGetPenalty();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				getException().clear();
				getException().addAll((Collection<? extends ResultsException>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__BOW_OR_LANE_NUMBER:
				setBowOrLaneNumber((Integer)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__NAME:
				setName((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STATUS_ID:
				setStatusId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STROKE_NAME:
				setStrokeName((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				setTimingRace((TimingRace)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__COMMENTS:
				setComments((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_STATUS:
				setTimingStatus((TimingStatus)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__ELIGIBILITY_STATUS:
				setEligibilityStatus((EligibilityStatus)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING:
				setCrossing((Crossing)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY:
				setPenalty((PenaltyAssessment)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				getException().clear();
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__BOW_OR_LANE_NUMBER:
				setBowOrLaneNumber(BOW_OR_LANE_NUMBER_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__NAME:
				setName(NAME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STATUS_ID:
				setStatusId(STATUS_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STROKE_NAME:
				setStrokeName(STROKE_NAME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				setTimingRace((TimingRace)null);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__COMMENTS:
				setComments(COMMENTS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_STATUS:
				setTimingStatus(TIMING_STATUS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__ELIGIBILITY_STATUS:
				setEligibilityStatus(ELIGIBILITY_STATUS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING:
				setCrossing((Crossing)null);
				return;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY:
				setPenalty((PenaltyAssessment)null);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION:
				return exception != null && !exception.isEmpty();
			case TimingDataInterchangePackage.TIMING_RACING_CREW__BOW_OR_LANE_NUMBER:
				return bowOrLaneNumber != BOW_OR_LANE_NUMBER_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STATUS_ID:
				return STATUS_ID_EDEFAULT == null ? statusId != null : !STATUS_ID_EDEFAULT.equals(statusId);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__STROKE_NAME:
				return STROKE_NAME_EDEFAULT == null ? strokeName != null : !STROKE_NAME_EDEFAULT.equals(strokeName);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE:
				return getTimingRace() != null;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__COMMENTS:
				return COMMENTS_EDEFAULT == null ? comments != null : !COMMENTS_EDEFAULT.equals(comments);
			case TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_STATUS:
				return timingStatus != TIMING_STATUS_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__ELIGIBILITY_STATUS:
				return eligibilityStatus != ELIGIBILITY_STATUS_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__CROSSING:
				return crossing != null;
			case TimingDataInterchangePackage.TIMING_RACING_CREW__PENALTY:
				return penalty != null;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (bowOrLaneNumber: ");
		result.append(bowOrLaneNumber);
		result.append(", name: ");
		result.append(name);
		result.append(", statusId: ");
		result.append(statusId);
		result.append(", strokeName: ");
		result.append(strokeName);
		result.append(", comments: ");
		result.append(comments);
		result.append(", timingStatus: ");
		result.append(timingStatus);
		result.append(", eligibilityStatus: ");
		result.append(eligibilityStatus);
		result.append(')');
		return result.toString();
	}

} //TimingRacingCrewImpl
