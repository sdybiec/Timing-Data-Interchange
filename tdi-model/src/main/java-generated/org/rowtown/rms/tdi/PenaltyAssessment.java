/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Penalty Assessment</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.PenaltyAssessment#getType <em>Type</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.PenaltyAssessment#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.PenaltyAssessment#getCode <em>Code</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.PenaltyAssessment#getDescription <em>Description</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.PenaltyAssessment#getAssessment <em>Assessment</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment()
 * @model
 * @generated
 */
public interface PenaltyAssessment extends EObject {
	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.PenaltyType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see org.rowtown.rms.tdi.PenaltyType
	 * @see #setType(PenaltyType)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment_Type()
	 * @model
	 * @generated
	 */
	PenaltyType getType();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.PenaltyAssessment#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see org.rowtown.rms.tdi.PenaltyType
	 * @see #getType()
	 * @generated
	 */
	void setType(PenaltyType value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.PenaltyAssessment#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Code</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Code</em>' attribute.
	 * @see #setCode(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment_Code()
	 * @model
	 * @generated
	 */
	String getCode();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.PenaltyAssessment#getCode <em>Code</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Code</em>' attribute.
	 * @see #getCode()
	 * @generated
	 */
	void setCode(String value);

	/**
	 * Returns the value of the '<em><b>Description</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Description</em>' attribute.
	 * @see #setDescription(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment_Description()
	 * @model
	 * @generated
	 */
	String getDescription();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.PenaltyAssessment#getDescription <em>Description</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Description</em>' attribute.
	 * @see #getDescription()
	 * @generated
	 */
	void setDescription(String value);

	/**
	 * Returns the value of the '<em><b>Assessment</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Assessment</em>' attribute.
	 * @see #setAssessment(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyAssessment_Assessment()
	 * @model default="0"
	 * @generated
	 */
	int getAssessment();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.PenaltyAssessment#getAssessment <em>Assessment</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Assessment</em>' attribute.
	 * @see #getAssessment()
	 * @generated
	 */
	void setAssessment(int value);

} // PenaltyAssessment
