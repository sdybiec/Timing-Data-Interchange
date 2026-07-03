/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.ResultsVersion;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingStationKey;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Station Key</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingStationKeyImpl#getVersionId <em>Version Id</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingStationKeyImpl extends TimingMilestoneKeyImpl implements TimingStationKey {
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
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingStationKeyImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_STATION_KEY;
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
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_STATION_KEY__VERSION_ID, oldVersionId, versionId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_STATION_KEY__VERSION_ID:
				return getVersionId();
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
			case TimingDataInterchangePackage.TIMING_STATION_KEY__VERSION_ID:
				setVersionId((ResultsVersion)newValue);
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
			case TimingDataInterchangePackage.TIMING_STATION_KEY__VERSION_ID:
				setVersionId(VERSION_ID_EDEFAULT);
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
			case TimingDataInterchangePackage.TIMING_STATION_KEY__VERSION_ID:
				return versionId != VERSION_ID_EDEFAULT;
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
		result.append(" (versionId: ");
		result.append(versionId);
		result.append(')');
		return result.toString();
	}

} //TimingStationKeyImpl
