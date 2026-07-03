/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Racing Crew</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getException <em>Exception</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getBowOrLaneNumber <em>Bow Or Lane Number</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getStatusId <em>Status Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getStrokeName <em>Stroke Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace <em>Timing Race</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getComments <em>Comments</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingStatus <em>Timing Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getEligibilityStatus <em>Eligibility Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getCrossing <em>Crossing</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRacingCrew#getPenalty <em>Penalty</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew()
 * @model
 * @generated
 */
public interface TimingRacingCrew extends EObject {
	/**
	 * Returns the value of the '<em><b>Exception</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.ResultsException}.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew <em>Timed Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Exception</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_Exception()
	 * @see org.rowtown.rms.tdi.ResultsException#getTimedRacingCrew
	 * @model opposite="timedRacingCrew" containment="true"
	 * @generated
	 */
	EList<ResultsException> getException();

	/**
	 * Returns the value of the '<em><b>Bow Or Lane Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bow Or Lane Number</em>' attribute.
	 * @see #setBowOrLaneNumber(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_BowOrLaneNumber()
	 * @model unique="false" dataType="org.eclipse.emf.ecore.xml.type.Int"
	 * @generated
	 */
	int getBowOrLaneNumber();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getBowOrLaneNumber <em>Bow Or Lane Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bow Or Lane Number</em>' attribute.
	 * @see #getBowOrLaneNumber()
	 * @generated
	 */
	void setBowOrLaneNumber(int value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_Name()
	 * @model unique="false" dataType="org.eclipse.emf.ecore.xml.type.String"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Status Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Status Id</em>' attribute.
	 * @see #setStatusId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_StatusId()
	 * @model unique="false" dataType="org.eclipse.emf.ecore.xml.type.String"
	 * @generated
	 */
	String getStatusId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getStatusId <em>Status Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Status Id</em>' attribute.
	 * @see #getStatusId()
	 * @generated
	 */
	void setStatusId(String value);

	/**
	 * Returns the value of the '<em><b>Stroke Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stroke Name</em>' attribute.
	 * @see #setStrokeName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_StrokeName()
	 * @model
	 * @generated
	 */
	String getStrokeName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getStrokeName <em>Stroke Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stroke Name</em>' attribute.
	 * @see #getStrokeName()
	 * @generated
	 */
	void setStrokeName(String value);

	/**
	 * Returns the value of the '<em><b>Timing Race</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRace#getTimingRacingCrew <em>Timing Racing Crew</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Race</em>' container reference.
	 * @see #setTimingRace(TimingRace)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_TimingRace()
	 * @see org.rowtown.rms.tdi.TimingRace#getTimingRacingCrew
	 * @model opposite="timingRacingCrew" transient="false"
	 * @generated
	 */
	TimingRace getTimingRace();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace <em>Timing Race</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Race</em>' container reference.
	 * @see #getTimingRace()
	 * @generated
	 */
	void setTimingRace(TimingRace value);

	/**
	 * Returns the value of the '<em><b>Comments</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Comments</em>' attribute.
	 * @see #setComments(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_Comments()
	 * @model
	 * @generated
	 */
	String getComments();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getComments <em>Comments</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comments</em>' attribute.
	 * @see #getComments()
	 * @generated
	 */
	void setComments(String value);

	/**
	 * Returns the value of the '<em><b>Timing Status</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.TimingStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimingStatus
	 * @see #setTimingStatus(TimingStatus)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_TimingStatus()
	 * @model
	 * @generated
	 */
	TimingStatus getTimingStatus();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingStatus <em>Timing Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimingStatus
	 * @see #getTimingStatus()
	 * @generated
	 */
	void setTimingStatus(TimingStatus value);

	/**
	 * Returns the value of the '<em><b>Eligibility Status</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.EligibilityStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Eligibility Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.EligibilityStatus
	 * @see #setEligibilityStatus(EligibilityStatus)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_EligibilityStatus()
	 * @model
	 * @generated
	 */
	EligibilityStatus getEligibilityStatus();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getEligibilityStatus <em>Eligibility Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Eligibility Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.EligibilityStatus
	 * @see #getEligibilityStatus()
	 * @generated
	 */
	void setEligibilityStatus(EligibilityStatus value);

	/**
	 * Returns the value of the '<em><b>Crossing</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Crossing</em>' reference.
	 * @see #setCrossing(Crossing)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_Crossing()
	 * @model
	 * @generated
	 */
	Crossing getCrossing();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getCrossing <em>Crossing</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Crossing</em>' reference.
	 * @see #getCrossing()
	 * @generated
	 */
	void setCrossing(Crossing value);

	/**
	 * Returns the value of the '<em><b>Penalty</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Penalty</em>' reference.
	 * @see #setPenalty(PenaltyAssessment)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRacingCrew_Penalty()
	 * @model
	 * @generated
	 */
	PenaltyAssessment getPenalty();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRacingCrew#getPenalty <em>Penalty</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Penalty</em>' reference.
	 * @see #getPenalty()
	 * @generated
	 */
	void setPenalty(PenaltyAssessment value);

} // TimingRacingCrew
