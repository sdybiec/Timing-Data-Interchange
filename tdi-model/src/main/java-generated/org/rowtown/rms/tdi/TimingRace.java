/**
 */
package org.rowtown.rms.tdi;

import java.time.LocalDate;
import java.time.LocalTime;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Race</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getId <em>Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getTimingRacingCrew <em>Timing Racing Crew</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getEventId <em>Event Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getStageId <em>Stage Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getRaceId <em>Race Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getRaceNumber <em>Race Number</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getProgressionRule <em>Progression Rule</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getWinningTime <em>Winning Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getTimingMethod <em>Timing Method</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getStatus <em>Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getShellType <em>Shell Type</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getScheduledDate <em>Scheduled Date</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getScheduledTime <em>Scheduled Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRace#getTimingRegatta <em>Timing Regatta</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace()
 * @model
 * @generated
 */
public interface TimingRace extends EObject {
	/**
	 * Returns the value of the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Id</em>' attribute.
	 * @see #setId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_Id()
	 * @model
	 * @generated
	 */
	String getId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getId <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Id</em>' attribute.
	 * @see #getId()
	 * @generated
	 */
	void setId(String value);

	/**
	 * Returns the value of the '<em><b>Timing Racing Crew</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.TimingRacingCrew}.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Racing Crew</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_TimingRacingCrew()
	 * @see org.rowtown.rms.tdi.TimingRacingCrew#getTimingRace
	 * @model opposite="timingRace" containment="true" keys="bowOrLaneNumber"
	 * @generated
	 */
	EList<TimingRacingCrew> getTimingRacingCrew();

	/**
	 * Returns the value of the '<em><b>Event Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Event Id</em>' attribute.
	 * @see #setEventId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_EventId()
	 * @model unique="false"
	 * @generated
	 */
	String getEventId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getEventId <em>Event Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Event Id</em>' attribute.
	 * @see #getEventId()
	 * @generated
	 */
	void setEventId(String value);

	/**
	 * Returns the value of the '<em><b>Stage Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Stage Id</em>' attribute.
	 * @see #setStageId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_StageId()
	 * @model unique="false"
	 * @generated
	 */
	String getStageId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getStageId <em>Stage Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Stage Id</em>' attribute.
	 * @see #getStageId()
	 * @generated
	 */
	void setStageId(String value);

	/**
	 * Returns the value of the '<em><b>Race Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Race Id</em>' attribute.
	 * @see #setRaceId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_RaceId()
	 * @model unique="false"
	 * @generated
	 */
	String getRaceId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getRaceId <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Id</em>' attribute.
	 * @see #getRaceId()
	 * @generated
	 */
	void setRaceId(String value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_Name()
	 * @model unique="false"
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Race Number</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Race Number</em>' attribute.
	 * @see #setRaceNumber(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_RaceNumber()
	 * @model
	 * @generated
	 */
	String getRaceNumber();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getRaceNumber <em>Race Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Number</em>' attribute.
	 * @see #getRaceNumber()
	 * @generated
	 */
	void setRaceNumber(String value);

	/**
	 * Returns the value of the '<em><b>Progression Rule</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Progression Rule</em>' attribute.
	 * @see #setProgressionRule(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_ProgressionRule()
	 * @model
	 * @generated
	 */
	String getProgressionRule();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getProgressionRule <em>Progression Rule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Progression Rule</em>' attribute.
	 * @see #getProgressionRule()
	 * @generated
	 */
	void setProgressionRule(String value);

	/**
	 * Returns the value of the '<em><b>Winning Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Winning Time</em>' attribute.
	 * @see #isSetWinningTime()
	 * @see #unsetWinningTime()
	 * @see #setWinningTime(long)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_WinningTime()
	 * @model unique="false" unsettable="true"
	 * @generated
	 */
	long getWinningTime();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getWinningTime <em>Winning Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Winning Time</em>' attribute.
	 * @see #isSetWinningTime()
	 * @see #unsetWinningTime()
	 * @see #getWinningTime()
	 * @generated
	 */
	void setWinningTime(long value);

	/**
	 * Unsets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getWinningTime <em>Winning Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetWinningTime()
	 * @see #getWinningTime()
	 * @see #setWinningTime(long)
	 * @generated
	 */
	void unsetWinningTime();

	/**
	 * Returns whether the value of the '{@link org.rowtown.rms.tdi.TimingRace#getWinningTime <em>Winning Time</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Winning Time</em>' attribute is set.
	 * @see #unsetWinningTime()
	 * @see #getWinningTime()
	 * @see #setWinningTime(long)
	 * @generated
	 */
	boolean isSetWinningTime();

	/**
	 * Returns the value of the '<em><b>Timing Method</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.TimingMethod}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Method</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimingMethod
	 * @see #isSetTimingMethod()
	 * @see #unsetTimingMethod()
	 * @see #setTimingMethod(TimingMethod)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_TimingMethod()
	 * @model unsettable="true" required="true"
	 * @generated
	 */
	TimingMethod getTimingMethod();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getTimingMethod <em>Timing Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Method</em>' attribute.
	 * @see org.rowtown.rms.tdi.TimingMethod
	 * @see #isSetTimingMethod()
	 * @see #unsetTimingMethod()
	 * @see #getTimingMethod()
	 * @generated
	 */
	void setTimingMethod(TimingMethod value);

	/**
	 * Unsets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getTimingMethod <em>Timing Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetTimingMethod()
	 * @see #getTimingMethod()
	 * @see #setTimingMethod(TimingMethod)
	 * @generated
	 */
	void unsetTimingMethod();

	/**
	 * Returns whether the value of the '{@link org.rowtown.rms.tdi.TimingRace#getTimingMethod <em>Timing Method</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Timing Method</em>' attribute is set.
	 * @see #unsetTimingMethod()
	 * @see #getTimingMethod()
	 * @see #setTimingMethod(TimingMethod)
	 * @generated
	 */
	boolean isSetTimingMethod();

	/**
	 * Returns the value of the '<em><b>Status</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.RaceStatus}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.RaceStatus
	 * @see #setStatus(RaceStatus)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_Status()
	 * @model
	 * @generated
	 */
	RaceStatus getStatus();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getStatus <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Status</em>' attribute.
	 * @see org.rowtown.rms.tdi.RaceStatus
	 * @see #getStatus()
	 * @generated
	 */
	void setStatus(RaceStatus value);

	/**
	 * Returns the value of the '<em><b>Shell Type</b></em>' attribute.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.ShellType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Shell Type</em>' attribute.
	 * @see org.rowtown.rms.tdi.ShellType
	 * @see #setShellType(ShellType)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_ShellType()
	 * @model
	 * @generated
	 */
	ShellType getShellType();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getShellType <em>Shell Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Shell Type</em>' attribute.
	 * @see org.rowtown.rms.tdi.ShellType
	 * @see #getShellType()
	 * @generated
	 */
	void setShellType(ShellType value);

	/**
	 * Returns the value of the '<em><b>Scheduled Date</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scheduled Date</em>' attribute.
	 * @see #setScheduledDate(LocalDate)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_ScheduledDate()
	 * @model dataType="org.rowtown.rms.tdi.LocalDate"
	 * @generated
	 */
	LocalDate getScheduledDate();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getScheduledDate <em>Scheduled Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scheduled Date</em>' attribute.
	 * @see #getScheduledDate()
	 * @generated
	 */
	void setScheduledDate(LocalDate value);

	/**
	 * Returns the value of the '<em><b>Scheduled Time</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Scheduled Time</em>' attribute.
	 * @see #setScheduledTime(LocalTime)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_ScheduledTime()
	 * @model dataType="org.rowtown.rms.tdi.LocalTime"
	 * @generated
	 */
	LocalTime getScheduledTime();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getScheduledTime <em>Scheduled Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Scheduled Time</em>' attribute.
	 * @see #getScheduledTime()
	 * @generated
	 */
	void setScheduledTime(LocalTime value);

	/**
	 * Returns the value of the '<em><b>Timing Regatta</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRegatta#getTimingRace <em>Timing Race</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Regatta</em>' container reference.
	 * @see #setTimingRegatta(TimingRegatta)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRace_TimingRegatta()
	 * @see org.rowtown.rms.tdi.TimingRegatta#getTimingRace
	 * @model opposite="timingRace" transient="false"
	 * @generated
	 */
	TimingRegatta getTimingRegatta();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRace#getTimingRegatta <em>Timing Regatta</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Timing Regatta</em>' container reference.
	 * @see #getTimingRegatta()
	 * @generated
	 */
	void setTimingRegatta(TimingRegatta value);

} // TimingRace
