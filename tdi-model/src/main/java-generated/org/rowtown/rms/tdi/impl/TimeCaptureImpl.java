/**
 */
package org.rowtown.rms.tdi.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.rowtown.rms.tdi.TimeCapture;
import org.rowtown.rms.tdi.TimeContent;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Time Capture</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimeCaptureImpl#getTime <em>Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimeCaptureImpl#getTimeContent <em>Time Content</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimeCaptureImpl extends ObservationImpl implements TimeCapture {
	/**
	 * The default value of the '{@link #getTime() <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTime()
	 * @generated
	 * @ordered
	 */
	protected static final long TIME_EDEFAULT = 0L;

	/**
	 * The cached value of the '{@link #getTime() <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTime()
	 * @generated
	 * @ordered
	 */
	protected long time = TIME_EDEFAULT;

	/**
	 * The default value of the '{@link #getTimeContent() <em>Time Content</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimeContent()
	 * @generated
	 * @ordered
	 */
	protected static final TimeContent TIME_CONTENT_EDEFAULT = TimeContent.TIME_OF_DAY;

	/**
	 * The cached value of the '{@link #getTimeContent() <em>Time Content</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimeContent()
	 * @generated
	 * @ordered
	 */
	protected TimeContent timeContent = TIME_CONTENT_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimeCaptureImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIME_CAPTURE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public long getTime() {
		return time;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTime(long newTime) {
		long oldTime = time;
		time = newTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIME_CAPTURE__TIME, oldTime, time));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimeContent getTimeContent() {
		return timeContent;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimeContent(TimeContent newTimeContent) {
		TimeContent oldTimeContent = timeContent;
		timeContent = newTimeContent == null ? TIME_CONTENT_EDEFAULT : newTimeContent;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIME_CAPTURE__TIME_CONTENT, oldTimeContent, timeContent));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME:
				return getTime();
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME_CONTENT:
				return getTimeContent();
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
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME:
				setTime((Long)newValue);
				return;
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME_CONTENT:
				setTimeContent((TimeContent)newValue);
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
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME:
				setTime(TIME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME_CONTENT:
				setTimeContent(TIME_CONTENT_EDEFAULT);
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
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME:
				return time != TIME_EDEFAULT;
			case TimingDataInterchangePackage.TIME_CAPTURE__TIME_CONTENT:
				return timeContent != TIME_CONTENT_EDEFAULT;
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
		result.append(" (time: ");
		result.append(time);
		result.append(", timeContent: ");
		result.append(timeContent);
		result.append(')');
		return result.toString();
	}

} //TimeCaptureImpl
