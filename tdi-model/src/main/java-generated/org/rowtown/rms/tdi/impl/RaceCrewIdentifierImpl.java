/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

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
	 * The cached value of the '{@link #getRaceKey() <em>Race Key</em>}' containment reference.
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
		return raceKey;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetRaceKey(TimedRaceKey newRaceKey, NotificationChain msgs) {
		TimedRaceKey oldRaceKey = raceKey;
		raceKey = newRaceKey;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, oldRaceKey, newRaceKey);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceKey(TimedRaceKey newRaceKey) {
		if (newRaceKey != raceKey) {
			NotificationChain msgs = null;
			if (raceKey != null)
				msgs = ((InternalEObject)raceKey).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, null, msgs);
			if (newRaceKey != null)
				msgs = ((InternalEObject)newRaceKey).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, null, msgs);
			msgs = basicSetRaceKey(newRaceKey, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY, newRaceKey, newRaceKey));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.RACE_CREW_IDENTIFIER__RACE_KEY:
				return basicSetRaceKey(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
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
				return getRaceKey();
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
