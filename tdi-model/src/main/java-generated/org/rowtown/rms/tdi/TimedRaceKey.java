/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timed Race Key</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimedRaceKey#getEventId <em>Event Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimedRaceKey#getStageId <em>Stage Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.TimedRaceKey#getRaceId <em>Race Id</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRaceKey()
 * @model
 * @generated
 */
public interface TimedRaceKey extends RegattaKey {
	/**
	 * Returns the value of the '<em><b>Event Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Event Id</em>' attribute.
	 * @see #setEventId(String)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRaceKey_EventId()
	 * @model
	 * @generated
	 */
	String getEventId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimedRaceKey#getEventId <em>Event Id</em>}' attribute.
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
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRaceKey_StageId()
	 * @model
	 * @generated
	 */
	String getStageId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimedRaceKey#getStageId <em>Stage Id</em>}' attribute.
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
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimedRaceKey_RaceId()
	 * @model
	 * @generated
	 */
	String getRaceId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimedRaceKey#getRaceId <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Race Id</em>' attribute.
	 * @see #getRaceId()
	 * @generated
	 */
	void setRaceId(String value);

} // TimedRaceKey
