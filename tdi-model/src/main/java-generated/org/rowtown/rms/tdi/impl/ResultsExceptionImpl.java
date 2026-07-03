/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EcoreUtil;

import org.rowtown.rms.tdi.ResultsException;
import org.rowtown.rms.tdi.Severity;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingRacingCrew;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Results Exception</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.ResultsExceptionImpl#getMessage <em>Message</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.ResultsExceptionImpl#getSeverity <em>Severity</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.ResultsExceptionImpl#getTimedRacingCrew <em>Timed Racing Crew</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResultsExceptionImpl extends MinimalEObjectImpl.Container implements ResultsException {
	/**
	 * The default value of the '{@link #getMessage() <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMessage()
	 * @generated
	 * @ordered
	 */
	protected static final String MESSAGE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getMessage() <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMessage()
	 * @generated
	 * @ordered
	 */
	protected String message = MESSAGE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeverity() <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverity()
	 * @generated
	 * @ordered
	 */
	protected static final Severity SEVERITY_EDEFAULT = Severity.OK;

	/**
	 * The cached value of the '{@link #getSeverity() <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeverity()
	 * @generated
	 * @ordered
	 */
	protected Severity severity = SEVERITY_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResultsExceptionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.RESULTS_EXCEPTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getMessage() {
		return message;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMessage(String newMessage) {
		String oldMessage = message;
		message = newMessage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RESULTS_EXCEPTION__MESSAGE, oldMessage, message));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Severity getSeverity() {
		return severity;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeverity(Severity newSeverity) {
		Severity oldSeverity = severity;
		severity = newSeverity == null ? SEVERITY_EDEFAULT : newSeverity;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RESULTS_EXCEPTION__SEVERITY, oldSeverity, severity));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRacingCrew getTimedRacingCrew() {
		if (eContainerFeatureID() != TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW) return null;
		return (TimingRacingCrew)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTimedRacingCrew(TimingRacingCrew newTimedRacingCrew, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newTimedRacingCrew, TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimedRacingCrew(TimingRacingCrew newTimedRacingCrew) {
		if (newTimedRacingCrew != eInternalContainer() || (eContainerFeatureID() != TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW && newTimedRacingCrew != null)) {
			if (EcoreUtil.isAncestor(this, newTimedRacingCrew))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTimedRacingCrew != null)
				msgs = ((InternalEObject)newTimedRacingCrew).eInverseAdd(this, TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION, TimingRacingCrew.class, msgs);
			msgs = basicSetTimedRacingCrew(newTimedRacingCrew, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW, newTimedRacingCrew, newTimedRacingCrew));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetTimedRacingCrew((TimingRacingCrew)otherEnd, msgs);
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				return basicSetTimedRacingCrew(null, msgs);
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				return eInternalContainer().eInverseRemove(this, TimingDataInterchangePackage.TIMING_RACING_CREW__EXCEPTION, TimingRacingCrew.class, msgs);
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__MESSAGE:
				return getMessage();
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__SEVERITY:
				return getSeverity();
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				return getTimedRacingCrew();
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__MESSAGE:
				setMessage((String)newValue);
				return;
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__SEVERITY:
				setSeverity((Severity)newValue);
				return;
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				setTimedRacingCrew((TimingRacingCrew)newValue);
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__MESSAGE:
				setMessage(MESSAGE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__SEVERITY:
				setSeverity(SEVERITY_EDEFAULT);
				return;
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				setTimedRacingCrew((TimingRacingCrew)null);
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
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__MESSAGE:
				return MESSAGE_EDEFAULT == null ? message != null : !MESSAGE_EDEFAULT.equals(message);
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__SEVERITY:
				return severity != SEVERITY_EDEFAULT;
			case TimingDataInterchangePackage.RESULTS_EXCEPTION__TIMED_RACING_CREW:
				return getTimedRacingCrew() != null;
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
		result.append(" (message: ");
		result.append(message);
		result.append(", severity: ");
		result.append(severity);
		result.append(')');
		return result.toString();
	}

} //ResultsExceptionImpl
