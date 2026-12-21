/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Crew Identification</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.CrewIdentification#getIdentifier <em>Identifier</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrewIdentification()
 * @model
 * @generated
 */
public interface CrewIdentification extends Observation {
	/**
	 * Returns the value of the '<em><b>Identifier</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Identifier</em>' containment reference.
	 * @see #setIdentifier(CrewIdentifier)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrewIdentification_Identifier()
	 * @model containment="true"
	 * @generated
	 */
	CrewIdentifier getIdentifier();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.CrewIdentification#getIdentifier <em>Identifier</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Identifier</em>' containment reference.
	 * @see #getIdentifier()
	 * @generated
	 */
	void setIdentifier(CrewIdentifier value);

} // CrewIdentification
