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

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

import org.rowtown.rms.tdi.Crossing;
import org.rowtown.rms.tdi.MilestonePosition;
import org.rowtown.rms.tdi.ResultsVersion;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingRegatta;
import org.rowtown.rms.tdi.TimingStation;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Station</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getCrossing <em>Crossing</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getRaceCourseId <em>Race Course Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getMilestoneId <em>Milestone Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getVersionId <em>Version Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getPosition <em>Position</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getProgressDistance <em>Progress Distance</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationImpl#getTimingRegatta <em>Timing Regatta</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingStationImpl extends MinimalEObjectImpl.Container implements TimingStation {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The cached value of the '{@link #getCrossing() <em>Crossing</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCrossing()
	 * @generated
	 * @ordered
	 */
	protected EList<Crossing> crossing;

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
	 * The default value of the '{@link #getRaceCourseId() <em>Race Course Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceCourseId()
	 * @generated
	 * @ordered
	 */
	protected static final String RACE_COURSE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRaceCourseId() <em>Race Course Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceCourseId()
	 * @generated
	 * @ordered
	 */
	protected String raceCourseId = RACE_COURSE_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getMilestoneId() <em>Milestone Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMilestoneId()
	 * @generated
	 * @ordered
	 */
	protected static final String MILESTONE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMilestoneId() <em>Milestone Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMilestoneId()
	 * @generated
	 * @ordered
	 */
	protected String milestoneId = MILESTONE_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getVersionId() <em>Version Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersionId()
	 * @generated
	 * @ordered
	 */
	protected static final ResultsVersion VERSION_ID_EDEFAULT = ResultsVersion.PRIMARY;

	/**
	 * The cached value of the '{@link #getVersionId() <em>Version Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVersionId()
	 * @generated
	 * @ordered
	 */
	protected ResultsVersion versionId = VERSION_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getPosition() <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosition()
	 * @generated
	 * @ordered
	 */
	protected static final MilestonePosition POSITION_EDEFAULT = MilestonePosition.START;

	/**
	 * The cached value of the '{@link #getPosition() <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPosition()
	 * @generated
	 * @ordered
	 */
	protected MilestonePosition position = POSITION_EDEFAULT;

	/**
	 * The default value of the '{@link #getProgressDistance() <em>Progress Distance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProgressDistance()
	 * @generated
	 * @ordered
	 */
	protected static final double PROGRESS_DISTANCE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getProgressDistance() <em>Progress Distance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProgressDistance()
	 * @generated
	 * @ordered
	 */
	protected double progressDistance = PROGRESS_DISTANCE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingStationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_STATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Crossing> getCrossing() {
		if (crossing == null) {
			crossing = new EObjectContainmentEList<Crossing>(Crossing.class, this, TimingDataInterchangePackage.TIMING_STATION__CROSSING);
		}
		return crossing;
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
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRaceCourseId() {
		return raceCourseId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceCourseId(String newRaceCourseId) {
		String oldRaceCourseId = raceCourseId;
		raceCourseId = newRaceCourseId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__RACE_COURSE_ID, oldRaceCourseId, raceCourseId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMilestoneId() {
		return milestoneId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMilestoneId(String newMilestoneId) {
		String oldMilestoneId = milestoneId;
		milestoneId = newMilestoneId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__MILESTONE_ID, oldMilestoneId, milestoneId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResultsVersion getVersionId() {
		return versionId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVersionId(ResultsVersion newVersionId) {
		ResultsVersion oldVersionId = versionId;
		versionId = newVersionId == null ? VERSION_ID_EDEFAULT : newVersionId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__VERSION_ID, oldVersionId, versionId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MilestonePosition getPosition() {
		return position;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPosition(MilestonePosition newPosition) {
		MilestonePosition oldPosition = position;
		position = newPosition == null ? POSITION_EDEFAULT : newPosition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__POSITION, oldPosition, position));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getProgressDistance() {
		return progressDistance;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProgressDistance(double newProgressDistance) {
		double oldProgressDistance = progressDistance;
		progressDistance = newProgressDistance;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__PROGRESS_DISTANCE, oldProgressDistance, progressDistance));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRegatta getTimingRegatta() {
		if (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA) return null;
		return (TimingRegatta)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTimingRegatta(TimingRegatta newTimingRegatta, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newTimingRegatta, TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingRegatta(TimingRegatta newTimingRegatta) {
		if (newTimingRegatta != eInternalContainer() || (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA && newTimingRegatta != null)) {
			if (EcoreUtil.isAncestor(this, newTimingRegatta))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTimingRegatta != null)
				msgs = ((InternalEObject)newTimingRegatta).eInverseAdd(this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION, TimingRegatta.class, msgs);
			msgs = basicSetTimingRegatta(newTimingRegatta, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA, newTimingRegatta, newTimingRegatta));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetTimingRegatta((TimingRegatta)otherEnd, msgs);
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
			case TimingDataInterchangePackage.TIMING_STATION__CROSSING:
				return ((InternalEList<?>)getCrossing()).basicRemove(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				return basicSetTimingRegatta(null, msgs);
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
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				return eInternalContainer().eInverseRemove(this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION, TimingRegatta.class, msgs);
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
			case TimingDataInterchangePackage.TIMING_STATION__ID:
				return getId();
			case TimingDataInterchangePackage.TIMING_STATION__CROSSING:
				return getCrossing();
			case TimingDataInterchangePackage.TIMING_STATION__NAME:
				return getName();
			case TimingDataInterchangePackage.TIMING_STATION__RACE_COURSE_ID:
				return getRaceCourseId();
			case TimingDataInterchangePackage.TIMING_STATION__MILESTONE_ID:
				return getMilestoneId();
			case TimingDataInterchangePackage.TIMING_STATION__VERSION_ID:
				return getVersionId();
			case TimingDataInterchangePackage.TIMING_STATION__POSITION:
				return getPosition();
			case TimingDataInterchangePackage.TIMING_STATION__PROGRESS_DISTANCE:
				return getProgressDistance();
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				return getTimingRegatta();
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
			case TimingDataInterchangePackage.TIMING_STATION__ID:
				setId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__CROSSING:
				getCrossing().clear();
				getCrossing().addAll((Collection<? extends Crossing>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__NAME:
				setName((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__RACE_COURSE_ID:
				setRaceCourseId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__MILESTONE_ID:
				setMilestoneId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__VERSION_ID:
				setVersionId((ResultsVersion)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__POSITION:
				setPosition((MilestonePosition)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__PROGRESS_DISTANCE:
				setProgressDistance((Double)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				setTimingRegatta((TimingRegatta)newValue);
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
			case TimingDataInterchangePackage.TIMING_STATION__ID:
				setId(ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__CROSSING:
				getCrossing().clear();
				return;
			case TimingDataInterchangePackage.TIMING_STATION__NAME:
				setName(NAME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__RACE_COURSE_ID:
				setRaceCourseId(RACE_COURSE_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__MILESTONE_ID:
				setMilestoneId(MILESTONE_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__VERSION_ID:
				setVersionId(VERSION_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__POSITION:
				setPosition(POSITION_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__PROGRESS_DISTANCE:
				setProgressDistance(PROGRESS_DISTANCE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				setTimingRegatta((TimingRegatta)null);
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
			case TimingDataInterchangePackage.TIMING_STATION__ID:
				return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
			case TimingDataInterchangePackage.TIMING_STATION__CROSSING:
				return crossing != null && !crossing.isEmpty();
			case TimingDataInterchangePackage.TIMING_STATION__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case TimingDataInterchangePackage.TIMING_STATION__RACE_COURSE_ID:
				return RACE_COURSE_ID_EDEFAULT == null ? raceCourseId != null : !RACE_COURSE_ID_EDEFAULT.equals(raceCourseId);
			case TimingDataInterchangePackage.TIMING_STATION__MILESTONE_ID:
				return MILESTONE_ID_EDEFAULT == null ? milestoneId != null : !MILESTONE_ID_EDEFAULT.equals(milestoneId);
			case TimingDataInterchangePackage.TIMING_STATION__VERSION_ID:
				return versionId != VERSION_ID_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_STATION__POSITION:
				return position != POSITION_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_STATION__PROGRESS_DISTANCE:
				return progressDistance != PROGRESS_DISTANCE_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA:
				return getTimingRegatta() != null;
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
		result.append(" (id: ");
		result.append(id);
		result.append(", name: ");
		result.append(name);
		result.append(", raceCourseId: ");
		result.append(raceCourseId);
		result.append(", milestoneId: ");
		result.append(milestoneId);
		result.append(", versionId: ");
		result.append(versionId);
		result.append(", position: ");
		result.append(position);
		result.append(", progressDistance: ");
		result.append(progressDistance);
		result.append(')');
		return result.toString();
	}

} //TimingStationImpl
