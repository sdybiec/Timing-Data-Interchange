/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingMilestoneKey;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Milestone Key</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingMilestoneKeyImpl#getMilestoneId <em>Milestone Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingMilestoneKeyImpl extends RaceCourseKeyImpl implements TimingMilestoneKey {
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingMilestoneKeyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_MILESTONE_KEY;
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
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_MILESTONE_KEY__MILESTONE_ID, oldMilestoneId, milestoneId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY__MILESTONE_ID:
				return getMilestoneId();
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
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY__MILESTONE_ID:
				setMilestoneId((String)newValue);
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
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY__MILESTONE_ID:
				setMilestoneId(MILESTONE_ID_EDEFAULT);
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
			case TimingDataInterchangePackage.TIMING_MILESTONE_KEY__MILESTONE_ID:
				return MILESTONE_ID_EDEFAULT == null ? milestoneId != null : !MILESTONE_ID_EDEFAULT.equals(milestoneId);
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
		result.append(" (milestoneId: ");
		result.append(milestoneId);
		result.append(')');
		return result.toString();
	}

} //TimingMilestoneKeyImpl
