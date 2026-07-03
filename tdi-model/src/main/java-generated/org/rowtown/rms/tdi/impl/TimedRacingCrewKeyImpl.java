/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.TimedRacingCrewKey;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timed Racing Crew Key</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimedRacingCrewKeyImpl#getLaneOrBowNumber <em>Lane Or Bow Number</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimedRacingCrewKeyImpl extends TimedRaceKeyImpl implements TimedRacingCrewKey {
	/**
	 * The default value of the '{@link #getLaneOrBowNumber() <em>Lane Or Bow Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLaneOrBowNumber()
	 * @generated
	 * @ordered
	 */
	protected static final int LANE_OR_BOW_NUMBER_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getLaneOrBowNumber() <em>Lane Or Bow Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLaneOrBowNumber()
	 * @generated
	 * @ordered
	 */
	protected int laneOrBowNumber = LANE_OR_BOW_NUMBER_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimedRacingCrewKeyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMED_RACING_CREW_KEY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getLaneOrBowNumber() {
		return laneOrBowNumber;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLaneOrBowNumber(int newLaneOrBowNumber) {
		int oldLaneOrBowNumber = laneOrBowNumber;
		laneOrBowNumber = newLaneOrBowNumber;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER, oldLaneOrBowNumber, laneOrBowNumber));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER:
				return getLaneOrBowNumber();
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
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER:
				setLaneOrBowNumber((Integer)newValue);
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
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER:
				setLaneOrBowNumber(LANE_OR_BOW_NUMBER_EDEFAULT);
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
			case TimingDataInterchangePackage.TIMED_RACING_CREW_KEY__LANE_OR_BOW_NUMBER:
				return laneOrBowNumber != LANE_OR_BOW_NUMBER_EDEFAULT;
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
		result.append(" (laneOrBowNumber: ");
		result.append(laneOrBowNumber);
		result.append(')');
		return result.toString();
	}

} //TimedRacingCrewKeyImpl
