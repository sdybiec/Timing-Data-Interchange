/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Race Course Key</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.RaceCourseKey#getRaceCourseId <em>Race Course Id</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRaceCourseKey()
 * @model
 * @generated
 */
public interface RaceCourseKey extends RegattaKey {
	/**
	 * Returns the value of the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Race Course Id</em>' attribute.
	 * @see #setRaceCourseId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRaceCourseKey_RaceCourseId()
	 * @model
	 * @generated
	 */
	String getRaceCourseId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.RaceCourseKey#getRaceCourseId <em>Race Course Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Course Id</em>' attribute.
	 * @see #getRaceCourseId()
	 * @generated
	 */
	void setRaceCourseId(String value);

} // RaceCourseKey
