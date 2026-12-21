/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Race Crew Identifier</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.RaceCrewIdentifier#getRaceKey <em>Race Key</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRaceCrewIdentifier()
 * @model
 * @generated
 */
public interface RaceCrewIdentifier extends CrewIdentifier {
	/**
	 * Returns the value of the '<em><b>Race Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Race Key</em>' containment reference.
	 * @see #setRaceKey(TimedRaceKey)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRaceCrewIdentifier_RaceKey()
	 * @model containment="true"
	 * @generated
	 */
	TimedRaceKey getRaceKey();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.RaceCrewIdentifier#getRaceKey <em>Race Key</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Key</em>' containment reference.
	 * @see #getRaceKey()
	 * @generated
	 */
	void setRaceKey(TimedRaceKey value);

} // RaceCrewIdentifier
