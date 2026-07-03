/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.RegattaCrewIdentifier;
import org.rowtown.rms.tdi.RegattaKey;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Regatta Crew Identifier</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.RegattaCrewIdentifierImpl#getRegattaKey <em>Regatta Key</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RegattaCrewIdentifierImpl extends CrewIdentifierImpl implements RegattaCrewIdentifier {
	/**
	 * The cached value of the '{@link #getRegattaKey() <em>Regatta Key</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegattaKey()
	 * @generated
	 * @ordered
	 */
	protected RegattaKey regattaKey;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RegattaCrewIdentifierImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.REGATTA_CREW_IDENTIFIER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RegattaKey getRegattaKey() {
		if (regattaKey != null && regattaKey.eIsProxy()) {
			InternalEObject oldRegattaKey = (InternalEObject)regattaKey;
			regattaKey = (RegattaKey)eResolveProxy(oldRegattaKey);
			if (regattaKey != oldRegattaKey) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY, oldRegattaKey, regattaKey));
			}
		}
		return regattaKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RegattaKey basicGetRegattaKey() {
		return regattaKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRegattaKey(RegattaKey newRegattaKey) {
		RegattaKey oldRegattaKey = regattaKey;
		regattaKey = newRegattaKey;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY, oldRegattaKey, regattaKey));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY:
				if (resolve) return getRegattaKey();
				return basicGetRegattaKey();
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
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY:
				setRegattaKey((RegattaKey)newValue);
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
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY:
				setRegattaKey((RegattaKey)null);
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
			case TimingDataInterchangePackage.REGATTA_CREW_IDENTIFIER__REGATTA_KEY:
				return regattaKey != null;
		}
		return super.eIsSet(featureID);
	}

} //RegattaCrewIdentifierImpl
