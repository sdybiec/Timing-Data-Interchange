/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Milestone Key</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingMilestoneKey#getMilestoneId <em>Milestone Id</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingMilestoneKey()
 * @model
 * @generated
 */
public interface TimingMilestoneKey extends RaceCourseKey {
	/**
	 * Returns the value of the '<em><b>Milestone Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Milestone Id</em>' attribute.
	 * @see #setMilestoneId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingMilestoneKey_MilestoneId()
	 * @model
	 * @generated
	 */
	String getMilestoneId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingMilestoneKey#getMilestoneId <em>Milestone Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Milestone Id</em>' attribute.
	 * @see #getMilestoneId()
	 * @generated
	 */
	void setMilestoneId(String value);

} // TimingMilestoneKey
