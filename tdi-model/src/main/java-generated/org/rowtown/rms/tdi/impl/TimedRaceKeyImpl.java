/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.TimedRaceKey;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timed Race Key</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimedRaceKeyImpl#getEventId <em>Event Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimedRaceKeyImpl#getStageId <em>Stage Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimedRaceKeyImpl#getRaceId <em>Race Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimedRaceKeyImpl extends RegattaKeyImpl implements TimedRaceKey {
	/**
	 * The default value of the '{@link #getEventId() <em>Event Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEventId()
	 * @generated
	 * @ordered
	 */
	protected static final String EVENT_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEventId() <em>Event Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEventId()
	 * @generated
	 * @ordered
	 */
	protected String eventId = EVENT_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getStageId() <em>Stage Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStageId()
	 * @generated
	 * @ordered
	 */
	protected static final String STAGE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getStageId() <em>Stage Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStageId()
	 * @generated
	 * @ordered
	 */
	protected String stageId = STAGE_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getRaceId() <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceId()
	 * @generated
	 * @ordered
	 */
	protected static final String RACE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRaceId() <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceId()
	 * @generated
	 * @ordered
	 */
	protected String raceId = RACE_ID_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimedRaceKeyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMED_RACE_KEY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEventId() {
		return eventId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEventId(String newEventId) {
		String oldEventId = eventId;
		eventId = newEventId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMED_RACE_KEY__EVENT_ID, oldEventId, eventId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getStageId() {
		return stageId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStageId(String newStageId) {
		String oldStageId = stageId;
		stageId = newStageId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMED_RACE_KEY__STAGE_ID, oldStageId, stageId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRaceId() {
		return raceId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceId(String newRaceId) {
		String oldRaceId = raceId;
		raceId = newRaceId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMED_RACE_KEY__RACE_ID, oldRaceId, raceId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMED_RACE_KEY__EVENT_ID:
				return getEventId();
			case TimingDataInterchangePackage.TIMED_RACE_KEY__STAGE_ID:
				return getStageId();
			case TimingDataInterchangePackage.TIMED_RACE_KEY__RACE_ID:
				return getRaceId();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMED_RACE_KEY__EVENT_ID:
				setEventId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMED_RACE_KEY__STAGE_ID:
				setStageId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMED_RACE_KEY__RACE_ID:
				setRaceId((String)newValue);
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
			case TimingDataInterchangePackage.TIMED_RACE_KEY__EVENT_ID:
				setEventId(EVENT_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMED_RACE_KEY__STAGE_ID:
				setStageId(STAGE_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMED_RACE_KEY__RACE_ID:
				setRaceId(RACE_ID_EDEFAULT);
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
			case TimingDataInterchangePackage.TIMED_RACE_KEY__EVENT_ID:
				return EVENT_ID_EDEFAULT == null ? eventId != null : !EVENT_ID_EDEFAULT.equals(eventId);
			case TimingDataInterchangePackage.TIMED_RACE_KEY__STAGE_ID:
				return STAGE_ID_EDEFAULT == null ? stageId != null : !STAGE_ID_EDEFAULT.equals(stageId);
			case TimingDataInterchangePackage.TIMED_RACE_KEY__RACE_ID:
				return RACE_ID_EDEFAULT == null ? raceId != null : !RACE_ID_EDEFAULT.equals(raceId);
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
		result.append(" (eventId: ");
		result.append(eventId);
		result.append(", stageId: ");
		result.append(stageId);
		result.append(", raceId: ");
		result.append(raceId);
		result.append(')');
		return result.toString();
	}

} //TimedRaceKeyImpl
