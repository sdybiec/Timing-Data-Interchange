/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Crew Identifier</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.CrewIdentifier#getId <em>Id</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrewIdentifier()
 * @model abstract="true"
 * @generated
 */
public interface CrewIdentifier extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCrewIdentifier_Id()
	 * @model default="0"
	 * @generated
	 */
	int getId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.CrewIdentifier#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(int value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model
	 * @generated
	 */
	TimingRacingCrew resolveRacingCrew();

} // CrewIdentifier
