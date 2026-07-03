/**
 */
package org.rowtown.rms.tdi;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Regatta</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getTimingStation <em>Timing Station</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getTimingRace <em>Timing Race</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getPenalty <em>Penalty</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getRegattaId <em>Regatta Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getDay <em>Day</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getMonth <em>Month</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getYear <em>Year</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimingRegatta#getShortName <em>Short Name</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta()
 * @model
 * @generated
 */
public interface TimingRegatta extends EObject {
	/**
	 * Returns the value of the '<em><b>Timing Station</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.TimingStation}.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingStation#getTimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Station</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_TimingStation()
	 * @see org.rowtown.rms.tdi.TimingStation#getTimingRegatta
	 * @model opposite="timingRegatta" containment="true"
	 * @generated
	 */
	EList<TimingStation> getTimingStation();

	/**
	 * Returns the value of the '<em><b>Timing Race</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.TimingRace}.
	 * It is bidirectional and its opposite is '{@link org.rowtown.rms.tdi.TimingRace#getTimingRegatta <em>Timing Regatta</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Timing Race</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_TimingRace()
	 * @see org.rowtown.rms.tdi.TimingRace#getTimingRegatta
	 * @model opposite="timingRegatta" containment="true" keys="eventId raceId stageId"
	 * @generated
	 */
	EList<TimingRace> getTimingRace();

	/**
	 * Returns the value of the '<em><b>Penalty</b></em>' containment reference list.
	 * The list contents are of type {@link org.rowtown.rms.tdi.PenaltyAssessment}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Penalty</em>' containment reference list.
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_Penalty()
	 * @model containment="true"
	 * @generated
	 */
	EList<PenaltyAssessment> getPenalty();

	/**
	 * Returns the value of the '<em><b>Regatta Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Regatta Id</em>' attribute.
	 * @see #setRegattaId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_RegattaId()
	 * @model unique="false"
	 * @generated
	 */
	String getRegattaId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getRegattaId <em>Regatta Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Regatta Id</em>' attribute.
	 * @see #getRegattaId()
	 * @generated
	 */
	void setRegattaId(String value);

	/**
	 * Returns the value of the '<em><b>Day</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Day</em>' attribute.
	 * @see #isSetDay()
	 * @see #unsetDay()
	 * @see #setDay(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_Day()
	 * @model unique="false" unsettable="true"
	 * @generated
	 */
	int getDay();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Day</em>' attribute.
	 * @see #isSetDay()
	 * @see #unsetDay()
	 * @see #getDay()
	 * @generated
	 */
	void setDay(int value);

	/**
	 * Unsets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getDay <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetDay()
	 * @see #getDay()
	 * @see #setDay(int)
	 * @generated
	 */
	void unsetDay();

	/**
	 * Returns whether the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getDay <em>Day</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Day</em>' attribute is set.
	 * @see #unsetDay()
	 * @see #getDay()
	 * @see #setDay(int)
	 * @generated
	 */
	boolean isSetDay();

	/**
	 * Returns the value of the '<em><b>Month</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Month</em>' attribute.
	 * @see #isSetMonth()
	 * @see #unsetMonth()
	 * @see #setMonth(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_Month()
	 * @model unique="false" unsettable="true"
	 * @generated
	 */
	int getMonth();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getMonth <em>Month</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Month</em>' attribute.
	 * @see #isSetMonth()
	 * @see #unsetMonth()
	 * @see #getMonth()
	 * @generated
	 */
	void setMonth(int value);

	/**
	 * Unsets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getMonth <em>Month</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetMonth()
	 * @see #getMonth()
	 * @see #setMonth(int)
	 * @generated
	 */
	void unsetMonth();

	/**
	 * Returns whether the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getMonth <em>Month</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Month</em>' attribute is set.
	 * @see #unsetMonth()
	 * @see #getMonth()
	 * @see #setMonth(int)
	 * @generated
	 */
	boolean isSetMonth();

	/**
	 * Returns the value of the '<em><b>Year</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Year</em>' attribute.
	 * @see #isSetYear()
	 * @see #unsetYear()
	 * @see #setYear(int)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_Year()
	 * @model unique="false" unsettable="true"
	 * @generated
	 */
	int getYear();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getYear <em>Year</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Year</em>' attribute.
	 * @see #isSetYear()
	 * @see #unsetYear()
	 * @see #getYear()
	 * @generated
	 */
	void setYear(int value);

	/**
	 * Unsets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getYear <em>Year</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isSetYear()
	 * @see #getYear()
	 * @see #setYear(int)
	 * @generated
	 */
	void unsetYear();

	/**
	 * Returns whether the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getYear <em>Year</em>}' attribute is set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return whether the value of the '<em>Year</em>' attribute is set.
	 * @see #unsetYear()
	 * @see #getYear()
	 * @see #setYear(int)
	 * @generated
	 */
	boolean isSetYear();

	/**
	 * Returns the value of the '<em><b>Short Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Short Name</em>' attribute.
	 * @see #setShortName(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingRegatta_ShortName()
	 * @model
	 * @generated
	 */
	String getShortName();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingRegatta#getShortName <em>Short Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Short Name</em>' attribute.
	 * @see #getShortName()
	 * @generated
	 */
	void setShortName(String value);

} // TimingRegatta
