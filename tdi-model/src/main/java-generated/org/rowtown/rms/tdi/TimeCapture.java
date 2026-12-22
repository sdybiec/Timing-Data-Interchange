/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Time Capture</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimeCapture#getTime <em>Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimeCapture#getTimeContent <em>Time Content</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimeCapture()
 * @model
 * @generated
 */
public interface TimeCapture extends Observation {
	/**
	 * Returns the value of the '<em><b>Time</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time</em>' attribute.
	 * @see #setTime(long)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimeCapture_Time()
	 * @model default="0"
	 * @generated
	 */
	long getTime();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimeCapture#getTime <em>Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time</em>' attribute.
	 * @see #getTime()
	 * @generated
	 */
	void setTime(long value);

	/**
	 * Returns the value of the '<em><b>Time Content</b></em>' attribute.
	 * The default value is <code>"timeOfDay"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.TimeContent}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Time Content</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimeContent
	 * @see #setTimeContent(TimeContent)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimeCapture_TimeContent()
	 * @model default="timeOfDay"
	 * @generated
	 */
	TimeContent getTimeContent();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimeCapture#getTimeContent <em>Time Content</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Time Content</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimeContent
	 * @see #getTimeContent()
	 * @generated
	 */
	void setTimeContent(TimeContent value);

} // TimeCapture
