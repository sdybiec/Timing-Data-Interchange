/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.RaceCourseKey;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Race Course Key</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.RaceCourseKeyImpl#getRaceCourseId <em>Race Course Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RaceCourseKeyImpl extends RegattaKeyImpl implements RaceCourseKey {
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RaceCourseKeyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.RACE_COURSE_KEY;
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
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RACE_COURSE_KEY__RACE_COURSE_ID, oldRaceCourseId, raceCourseId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.RACE_COURSE_KEY__RACE_COURSE_ID:
				return getRaceCourseId();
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
			case TimingDataInterchangePackage.RACE_COURSE_KEY__RACE_COURSE_ID:
				setRaceCourseId((String)newValue);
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
			case TimingDataInterchangePackage.RACE_COURSE_KEY__RACE_COURSE_ID:
				setRaceCourseId(RACE_COURSE_ID_EDEFAULT);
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
			case TimingDataInterchangePackage.RACE_COURSE_KEY__RACE_COURSE_ID:
				return RACE_COURSE_ID_EDEFAULT == null ? raceCourseId != null : !RACE_COURSE_ID_EDEFAULT.equals(raceCourseId);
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
		result.append(" (raceCourseId: ");
		result.append(raceCourseId);
		result.append(')');
		return result.toString();
	}

} //RaceCourseKeyImpl
