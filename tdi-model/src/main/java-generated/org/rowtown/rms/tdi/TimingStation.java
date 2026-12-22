/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Station</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getId <em>Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getCrossing <em>Crossing</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getRaceCourseId <em>Race Course Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getMilestoneId <em>Milestone Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getVersionId <em>Version Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getPosition <em>Position</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getProgressDistance <em>Progress Distance</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingStation#getTimingRegatta <em>Timing Regatta</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation()
 * @model
 * @generated
 */
public interface TimingStation extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_Id()
	 * @model
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Crossing</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.Crossing}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Crossing</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_Crossing()
	 * @model containment="true"
	 * @generated
	 */
	EList<Crossing> getCrossing();

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Race Course Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Race Course Id</em>' attribute.
	 * @see #setRaceCourseId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_RaceCourseId()
	 * @model
	 * @generated
	 */
	String getRaceCourseId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getRaceCourseId <em>Race Course Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Course Id</em>' attribute.
	 * @see #getRaceCourseId()
	 * @generated
	 */
	void setRaceCourseId(String value);

	/**
	 * Returns the value of the '<em><b>Milestone Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Milestone Id</em>' attribute.
	 * @see #setMilestoneId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_MilestoneId()
	 * @model unique="false"
	 * @generated
	 */
	String getMilestoneId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getMilestoneId <em>Milestone Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Milestone Id</em>' attribute.
	 * @see #getMilestoneId()
	 * @generated
	 */
	void setMilestoneId(String value);

	/**
	 * Returns the value of the '<em><b>Version Id</b></em>' attribute.
	 * The default value is <code>"Primary"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.ResultsVersion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version Id</em>' attribute.
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @see #setVersionId(ResultsVersion)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_VersionId()
	 * @model default="Primary"
	 * @generated
	 */
	ResultsVersion getVersionId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getVersionId <em>Version Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version Id</em>' attribute.
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @see #getVersionId()
	 * @generated
	 */
	void setVersionId(ResultsVersion value);

	/**
	 * Returns the value of the '<em><b>Position</b></em>' attribute.
	 * The default value is <code>"start"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.MilestonePosition}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Position</em>' attribute.
	 * @see org.rowtown.rms.tdi.MilestonePosition
	 * @see #setPosition(MilestonePosition)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_Position()
	 * @model default="start" required="true"
	 * @generated
	 */
	MilestonePosition getPosition();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getPosition <em>Position</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Position</em>' attribute.
	 * @see org.rowtown.rms.tdi.MilestonePosition
	 * @see #getPosition()
	 * @generated
	 */
	void setPosition(MilestonePosition value);

	/**
	 * Returns the value of the '<em><b>Progress Distance</b></em>' attribute.
	 * The default value is <code>"0.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Progress Distance</em>' attribute.
	 * @see #setProgressDistance(double)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_ProgressDistance()
	 * @model default="0.0" required="true"
	 * @generated
	 */
	double getProgressDistance();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getProgressDistance <em>Progress Distance</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Progress Distance</em>' attribute.
	 * @see #getProgressDistance()
	 * @generated
	 */
	void setProgressDistance(double value);

	/**
	 * Returns the value of the '<em><b>Timing Regatta</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRegatta#getTimingStation <em>Timing Station</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Regatta</em>' container reference.
	 * @see #setTimingRegatta(TimingRegatta)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStation_TimingRegatta()
	 * @see org.rowtown.rms.tdi.TimingRegatta#getTimingStation
	 * @model opposite="timingStation" transient="false"
	 * @generated
	 */
	TimingRegatta getTimingRegatta();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStation#getTimingRegatta <em>Timing Regatta</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Regatta</em>' container reference.
	 * @see #getTimingRegatta()
	 * @generated
	 */
	void setTimingRegatta(TimingRegatta value);

} // TimingStation
