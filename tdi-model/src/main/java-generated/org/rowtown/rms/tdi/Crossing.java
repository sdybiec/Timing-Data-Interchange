/**
 */
package org.rowtown.rms.tdi;

import java.time.LocalDate;
import java.time.LocalTime;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Crossing</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getIdentification <em>Identification</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getTimeCapture <em>Time Capture</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getCaptureStatus <em>Capture Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getPublishStatus <em>Publish Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getLastModifiedDate <em>Last Modified Date</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.Crossing#getLastModifiedTime <em>Last Modified Time</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing()
 * @model
 * @generated
 */
public interface Crossing extends EObject {
	/**
	 * Returns the value of the '<em><b>Identification</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Identification</em>' containment reference.
	 * @see #setIdentification(CrewIdentification)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_Identification()
	 * @model containment="true"
	 * @generated
	 */
	CrewIdentification getIdentification();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getIdentification <em>Identification</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Identification</em>' containment reference.
	 * @see #getIdentification()
	 * @generated
	 */
	void setIdentification(CrewIdentification value);

	/**
	 * Returns the value of the '<em><b>Time Capture</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time Capture</em>' containment reference.
	 * @see #setTimeCapture(TimeCapture)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_TimeCapture()
	 * @model containment="true"
	 * @generated
	 */
	TimeCapture getTimeCapture();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getTimeCapture <em>Time Capture</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time Capture</em>' containment reference.
	 * @see #getTimeCapture()
	 * @generated
	 */
	void setTimeCapture(TimeCapture value);

	/**
	 * Returns the value of the '<em><b>Capture Status</b></em>' attribute.
	 * The default value is <code>"expected"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.CaptureStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Capture Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.CaptureStatus
	 * @see #setCaptureStatus(CaptureStatus)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_CaptureStatus()
	 * @model default="expected"
	 * @generated
	 */
	CaptureStatus getCaptureStatus();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getCaptureStatus <em>Capture Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Capture Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.CaptureStatus
	 * @see #getCaptureStatus()
	 * @generated
	 */
	void setCaptureStatus(CaptureStatus value);

	/**
	 * Returns the value of the '<em><b>Publish Status</b></em>' attribute.
	 * The default value is <code>"unpublished"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.PublishStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Publish Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.PublishStatus
	 * @see #setPublishStatus(PublishStatus)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_PublishStatus()
	 * @model default="unpublished"
	 * @generated
	 */
	PublishStatus getPublishStatus();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getPublishStatus <em>Publish Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Publish Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.PublishStatus
	 * @see #getPublishStatus()
	 * @generated
	 */
	void setPublishStatus(PublishStatus value);

	/**
	 * Returns the value of the '<em><b>Last Modified Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Last Modified Date</em>' attribute.
	 * @see #setLastModifiedDate(LocalDate)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_LastModifiedDate()
	 * @model unique="false" dataType="org.rowtown.rms.tdi.LocalDate"
	 * @generated
	 */
	LocalDate getLastModifiedDate();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getLastModifiedDate <em>Last Modified Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Last Modified Date</em>' attribute.
	 * @see #getLastModifiedDate()
	 * @generated
	 */
	void setLastModifiedDate(LocalDate value);

	/**
	 * Returns the value of the '<em><b>Last Modified Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Last Modified Time</em>' attribute.
	 * @see #setLastModifiedTime(LocalTime)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrossing_LastModifiedTime()
	 * @model dataType="org.rowtown.rms.tdi.LocalTime"
	 * @generated
	 */
	LocalTime getLastModifiedTime();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.Crossing#getLastModifiedTime <em>Last Modified Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Last Modified Time</em>' attribute.
	 * @see #getLastModifiedTime()
	 * @generated
	 */
	void setLastModifiedTime(LocalTime value);

} // Crossing
