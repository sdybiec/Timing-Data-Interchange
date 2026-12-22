/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timed Racing Crew Key</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimedRacingCrewKey#getLaneOrBowNumber <em>Lane Or Bow Number</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRacingCrewKey()
 * @model
 * @generated
 */
public interface TimedRacingCrewKey extends TimedRaceKey {
	/**
	 * Returns the value of the '<em><b>Lane Or Bow Number</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lane Or Bow Number</em>' attribute.
	 * @see #setLaneOrBowNumber(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRacingCrewKey_LaneOrBowNumber()
	 * @model default="0"
	 * @generated
	 */
	int getLaneOrBowNumber();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimedRacingCrewKey#getLaneOrBowNumber <em>Lane Or Bow Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Lane Or Bow Number</em>' attribute.
	 * @see #getLaneOrBowNumber()
	 * @generated
	 */
	void setLaneOrBowNumber(int value);

} // TimedRacingCrewKey
