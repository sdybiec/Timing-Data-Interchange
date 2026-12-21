/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Regatta Crew Identifier</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.RegattaCrewIdentifier#getRegattaKey <em>Regatta Key</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRegattaCrewIdentifier()
 * @model
 * @generated
 */
public interface RegattaCrewIdentifier extends CrewIdentifier {
	/**
	 * Returns the value of the '<em><b>Regatta Key</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Regatta Key</em>' containment reference.
	 * @see #setRegattaKey(RegattaKey)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getRegattaCrewIdentifier_RegattaKey()
	 * @model containment="true"
	 * @generated
	 */
	RegattaKey getRegattaKey();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.RegattaCrewIdentifier#getRegattaKey <em>Regatta Key</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Regatta Key</em>' containment reference.
	 * @see #getRegattaKey()
	 * @generated
	 */
	void setRegattaKey(RegattaKey value);

} // RegattaCrewIdentifier
