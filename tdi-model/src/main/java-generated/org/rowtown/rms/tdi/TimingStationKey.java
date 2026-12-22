/**
 */
package org.rowtown.rms.tdi;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Timing Station Key</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.TimingStationKey#getVersionId <em>Version Id</em>}</li>
 * </ul>
 *
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStationKey()
 * @model
 * @generated
 */
public interface TimingStationKey extends TimingMilestoneKey {
	/**
	 * Returns the value of the '<em><b>Version Id</b></em>' attribute.
	 * The default value is <code>"Primary"</code>.
	 * The literals are from the enumeration {@link org.rowtown.rms.tdi.ResultsVersion}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Version Id</em>' attribute.
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @see #setVersionId(ResultsVersion)
	 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingStationKey_VersionId()
	 * @model default="Primary"
	 * @generated
	 */
	ResultsVersion getVersionId();

	/**
	 * Sets the value of the '{@link org.rowtown.rms.tdi.TimingStationKey#getVersionId <em>Version Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Version Id</em>' attribute.
	 * @see org.rowtown.rms.tdi.ResultsVersion
	 * @see #getVersionId()
	 * @generated
	 */
	void setVersionId(ResultsVersion value);

} // TimingStationKey
