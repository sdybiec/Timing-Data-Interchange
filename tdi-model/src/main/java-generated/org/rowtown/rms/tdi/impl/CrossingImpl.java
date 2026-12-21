/**
 */
package org.rowtown.rms.tdi.impl;

import java.time.LocalDate;
import java.time.LocalTime;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.rowtown.rms.tdi.CaptureStatus;
import org.rowtown.rms.tdi.CrewIdentification;
import org.rowtown.rms.tdi.Crossing;
import org.rowtown.rms.tdi.PublishStatus;
import org.rowtown.rms.tdi.TimeCapture;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Crossing</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getIdentification <em>Identification</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getTimeCapture <em>Time Capture</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getCaptureStatus <em>Capture Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getPublishStatus <em>Publish Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getLastModifiedDate <em>Last Modified Date</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.CrossingImpl#getLastModifiedTime <em>Last Modified Time</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CrossingImpl extends MinimalEObjectImpl.Container implements Crossing {
	/**
	 * The cached value of the '{@link #getIdentification() <em>Identification</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIdentification()
	 * @generated
	 * @ordered
	 */
	protected CrewIdentification identification;

	/**
	 * The cached value of the '{@link #getTimeCapture() <em>Time Capture</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimeCapture()
	 * @generated
	 * @ordered
	 */
	protected TimeCapture timeCapture;

	/**
	 * The default value of the '{@link #getCaptureStatus() <em>Capture Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCaptureStatus()
	 * @generated
	 * @ordered
	 */
	protected static final CaptureStatus CAPTURE_STATUS_EDEFAULT = CaptureStatus.EXPECTED;

	/**
	 * The cached value of the '{@link #getCaptureStatus() <em>Capture Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCaptureStatus()
	 * @generated
	 * @ordered
	 */
	protected CaptureStatus captureStatus = CAPTURE_STATUS_EDEFAULT;

	/**
	 * The default value of the '{@link #getPublishStatus() <em>Publish Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPublishStatus()
	 * @generated
	 * @ordered
	 */
	protected static final PublishStatus PUBLISH_STATUS_EDEFAULT = PublishStatus.UNPUBLISHED;

	/**
	 * The cached value of the '{@link #getPublishStatus() <em>Publish Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPublishStatus()
	 * @generated
	 * @ordered
	 */
	protected PublishStatus publishStatus = PUBLISH_STATUS_EDEFAULT;

	/**
	 * The default value of the '{@link #getLastModifiedDate() <em>Last Modified Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLastModifiedDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate LAST_MODIFIED_DATE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLastModifiedDate() <em>Last Modified Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLastModifiedDate()
	 * @generated
	 * @ordered
	 */
	protected LocalDate lastModifiedDate = LAST_MODIFIED_DATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getLastModifiedTime() <em>Last Modified Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLastModifiedTime()
	 * @generated
	 * @ordered
	 */
	protected static final LocalTime LAST_MODIFIED_TIME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getLastModifiedTime() <em>Last Modified Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLastModifiedTime()
	 * @generated
	 * @ordered
	 */
	protected LocalTime lastModifiedTime = LAST_MODIFIED_TIME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CrossingImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.CROSSING;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CrewIdentification getIdentification() {
		return identification;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetIdentification(CrewIdentification newIdentification, NotificationChain msgs) {
		CrewIdentification oldIdentification = identification;
		identification = newIdentification;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__IDENTIFICATION, oldIdentification, newIdentification);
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
	public void setIdentification(CrewIdentification newIdentification) {
		if (newIdentification != identification) {
			NotificationChain msgs = null;
			if (identification != null)
				msgs = ((InternalEObject)identification).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.CROSSING__IDENTIFICATION, null, msgs);
			if (newIdentification != null)
				msgs = ((InternalEObject)newIdentification).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.CROSSING__IDENTIFICATION, null, msgs);
			msgs = basicSetIdentification(newIdentification, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__IDENTIFICATION, newIdentification, newIdentification));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimeCapture getTimeCapture() {
		return timeCapture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTimeCapture(TimeCapture newTimeCapture, NotificationChain msgs) {
		TimeCapture oldTimeCapture = timeCapture;
		timeCapture = newTimeCapture;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__TIME_CAPTURE, oldTimeCapture, newTimeCapture);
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
	public void setTimeCapture(TimeCapture newTimeCapture) {
		if (newTimeCapture != timeCapture) {
			NotificationChain msgs = null;
			if (timeCapture != null)
				msgs = ((InternalEObject)timeCapture).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.CROSSING__TIME_CAPTURE, null, msgs);
			if (newTimeCapture != null)
				msgs = ((InternalEObject)newTimeCapture).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - TimingDataInterchangePackage.CROSSING__TIME_CAPTURE, null, msgs);
			msgs = basicSetTimeCapture(newTimeCapture, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__TIME_CAPTURE, newTimeCapture, newTimeCapture));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CaptureStatus getCaptureStatus() {
		return captureStatus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCaptureStatus(CaptureStatus newCaptureStatus) {
		CaptureStatus oldCaptureStatus = captureStatus;
		captureStatus = newCaptureStatus == null ? CAPTURE_STATUS_EDEFAULT : newCaptureStatus;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__CAPTURE_STATUS, oldCaptureStatus, captureStatus));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PublishStatus getPublishStatus() {
		return publishStatus;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPublishStatus(PublishStatus newPublishStatus) {
		PublishStatus oldPublishStatus = publishStatus;
		publishStatus = newPublishStatus == null ? PUBLISH_STATUS_EDEFAULT : newPublishStatus;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__PUBLISH_STATUS, oldPublishStatus, publishStatus));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LocalDate getLastModifiedDate() {
		return lastModifiedDate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLastModifiedDate(LocalDate newLastModifiedDate) {
		LocalDate oldLastModifiedDate = lastModifiedDate;
		lastModifiedDate = newLastModifiedDate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_DATE, oldLastModifiedDate, lastModifiedDate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LocalTime getLastModifiedTime() {
		return lastModifiedTime;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLastModifiedTime(LocalTime newLastModifiedTime) {
		LocalTime oldLastModifiedTime = lastModifiedTime;
		lastModifiedTime = newLastModifiedTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_TIME, oldLastModifiedTime, lastModifiedTime));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.CROSSING__IDENTIFICATION:
				return basicSetIdentification(null, msgs);
			case TimingDataInterchangePackage.CROSSING__TIME_CAPTURE:
				return basicSetTimeCapture(null, msgs);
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
			case TimingDataInterchangePackage.CROSSING__IDENTIFICATION:
				return getIdentification();
			case TimingDataInterchangePackage.CROSSING__TIME_CAPTURE:
				return getTimeCapture();
			case TimingDataInterchangePackage.CROSSING__CAPTURE_STATUS:
				return getCaptureStatus();
			case TimingDataInterchangePackage.CROSSING__PUBLISH_STATUS:
				return getPublishStatus();
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_DATE:
				return getLastModifiedDate();
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_TIME:
				return getLastModifiedTime();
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
			case TimingDataInterchangePackage.CROSSING__IDENTIFICATION:
				setIdentification((CrewIdentification)newValue);
				return;
			case TimingDataInterchangePackage.CROSSING__TIME_CAPTURE:
				setTimeCapture((TimeCapture)newValue);
				return;
			case TimingDataInterchangePackage.CROSSING__CAPTURE_STATUS:
				setCaptureStatus((CaptureStatus)newValue);
				return;
			case TimingDataInterchangePackage.CROSSING__PUBLISH_STATUS:
				setPublishStatus((PublishStatus)newValue);
				return;
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_DATE:
				setLastModifiedDate((LocalDate)newValue);
				return;
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_TIME:
				setLastModifiedTime((LocalTime)newValue);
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
			case TimingDataInterchangePackage.CROSSING__IDENTIFICATION:
				setIdentification((CrewIdentification)null);
				return;
			case TimingDataInterchangePackage.CROSSING__TIME_CAPTURE:
				setTimeCapture((TimeCapture)null);
				return;
			case TimingDataInterchangePackage.CROSSING__CAPTURE_STATUS:
				setCaptureStatus(CAPTURE_STATUS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.CROSSING__PUBLISH_STATUS:
				setPublishStatus(PUBLISH_STATUS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_DATE:
				setLastModifiedDate(LAST_MODIFIED_DATE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_TIME:
				setLastModifiedTime(LAST_MODIFIED_TIME_EDEFAULT);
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
			case TimingDataInterchangePackage.CROSSING__IDENTIFICATION:
				return identification != null;
			case TimingDataInterchangePackage.CROSSING__TIME_CAPTURE:
				return timeCapture != null;
			case TimingDataInterchangePackage.CROSSING__CAPTURE_STATUS:
				return captureStatus != CAPTURE_STATUS_EDEFAULT;
			case TimingDataInterchangePackage.CROSSING__PUBLISH_STATUS:
				return publishStatus != PUBLISH_STATUS_EDEFAULT;
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_DATE:
				return LAST_MODIFIED_DATE_EDEFAULT == null ? lastModifiedDate != null : !LAST_MODIFIED_DATE_EDEFAULT.equals(lastModifiedDate);
			case TimingDataInterchangePackage.CROSSING__LAST_MODIFIED_TIME:
				return LAST_MODIFIED_TIME_EDEFAULT == null ? lastModifiedTime != null : !LAST_MODIFIED_TIME_EDEFAULT.equals(lastModifiedTime);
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
		result.append(" (captureStatus: ");
		result.append(captureStatus);
		result.append(", publishStatus: ");
		result.append(publishStatus);
		result.append(", lastModifiedDate: ");
		result.append(lastModifiedDate);
		result.append(", lastModifiedTime: ");
		result.append(lastModifiedTime);
		result.append(')');
		return result.toString();
	}

} //CrossingImpl
