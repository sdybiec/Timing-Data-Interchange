/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.RaceCrewIdentifier;
import org.rowtown.rms.tdi.TimedRaceKey;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Race Crew Identifier</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.RaceCrewIdentifierImpl#getRaceKey <em>Race Key</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RaceCrewIdentifierImpl extends CrewIdentifierImpl implements RaceCrewIdentifier {
	/**
	 * The cached value of the '{@link #getRaceKey() <em>Race Key</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceKey()
	 * @generated
	 * @ordered
	 */
	protected TimedRaceKey raceKey;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RaceCrewIdentifierImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.RACE_CREW_IDENTIFIER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimedRaceKey getRaceKey() {
		if (raceKey != null && raceKey.eIsProxy()) {
			InternalEObject oldRaceKey = (InternalEObject)raceKey;
			raceKey = (TimedRaceKey)eResolveProxy(oldRaceKey);
			if (raceKey != oldRaceKey) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, oldRaceKey, raceKey));
			}
		}
		return raceKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TimedRaceKey basicGetRaceKey() {
		return raceKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceKey(TimedRaceKey newRaceKey) {
		TimedRaceKey oldRaceKey = raceKey;
		raceKey = newRaceKey;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, oldRaceKey, raceKey));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY:
				if (resolve) return getRaceKey();
				return basicGetRaceKey();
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
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY:
				setRaceKey((TimedRaceKey)newValue);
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
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY:
				setRaceKey((TimedRaceKey)null);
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
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY:
				return raceKey != null;
		}
		return super.eIsSet(featureID);
	}

} //RaceCrewIdentifierImpl
