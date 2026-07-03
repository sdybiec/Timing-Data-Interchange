/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Results Exception</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.ResultsException#getMessage <em>Message</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.ResultsException#getSeverity <em>Severity</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew <em>Timed Racing Crew</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getResultsException()
 * @model
 * @generated
 */
public interface ResultsException extends EObject {
	/**
	 * Returns the value of the '<em><b>Message</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Message</em>' attribute.
	 * @see #setMessage(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getResultsException_Message()
	 * @model unique="false" dataType="org.eclipse.emf.ecore.xml.type.String"
	 * @generated
	 */
	String getMessage();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.ResultsException#getMessage <em>Message</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Message</em>' attribute.
	 * @see #getMessage()
	 * @generated
	 */
	void setMessage(String value);

	/**
	 * Returns the value of the '<em><b>Severity</b></em>' attribute.
	 * The default value is <code>"OK"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.Severity}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Severity</em>' attribute.
	 * @see org.rowtown.rms.tdi.Severity
	 * @see #setSeverity(Severity)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getResultsException_Severity()
	 * @model default="OK" unique="false"
	 * @generated
	 */
	Severity getSeverity();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.ResultsException#getSeverity <em>Severity</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Severity</em>' attribute.
	 * @see org.rowtown.rms.tdi.Severity
	 * @see #getSeverity()
	 * @generated
	 */
	void setSeverity(Severity value);

	/**
	 * Returns the value of the '<em><b>Timed Racing Crew</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRacingCrew#getException <em>Exception</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timed Racing Crew</em>' container reference.
	 * @see #setTimedRacingCrew(TimingRacingCrew)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getResultsException_TimedRacingCrew()
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getException
	 * @model opposite="exception" transient="false"
	 * @generated
	 */
	TimingRacingCrew getTimedRacingCrew();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew <em>Timed Racing Crew</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timed Racing Crew</em>' container reference.
	 * @see #getTimedRacingCrew()
	 * @generated
	 */
	void setTimedRacingCrew(TimingRacingCrew value);

} // ResultsException
