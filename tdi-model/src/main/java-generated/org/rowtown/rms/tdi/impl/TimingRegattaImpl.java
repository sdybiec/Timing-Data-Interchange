/**
 */
package org.rowtown.rms.tdi.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.InternalEList;

import org.rowtown.rms.tdi.PenaltyAssessment;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRegatta;
import org.rowtown.rms.tdi.TimingStation;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Regatta</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getTimingStation <em>Timing Station</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getTimingRace <em>Timing Race</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getPenalty <em>Penalty</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getRegattaId <em>Regatta Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getDay <em>Day</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getMonth <em>Month</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getYear <em>Year</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRegattaImpl#getShortName <em>Short Name</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingRegattaImpl extends MinimalEObjectImpl.Container implements TimingRegatta {
	/**
	 * The cached value of the '{@link #getTimingStation() <em>Timing Station</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingStation()
	 * @generated
	 * @ordered
	 */
	protected EList<TimingStation> timingStation;

	/**
	 * The cached value of the '{@link #getTimingRace() <em>Timing Race</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingRace()
	 * @generated
	 * @ordered
	 */
	protected EList<TimingRace> timingRace;

	/**
	 * The cached value of the '{@link #getPenalty() <em>Penalty</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPenalty()
	 * @generated
	 * @ordered
	 */
	protected EList<PenaltyAssessment> penalty;

	/**
	 * The default value of the '{@link #getRegattaId() <em>Regatta Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegattaId()
	 * @generated
	 * @ordered
	 */
	protected static final String REGATTA_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRegattaId() <em>Regatta Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegattaId()
	 * @generated
	 * @ordered
	 */
	protected String regattaId = REGATTA_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected static final int DAY_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDay() <em>Day</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDay()
	 * @generated
	 * @ordered
	 */
	protected int day = DAY_EDEFAULT;

	/**
	 * This is true if the Day attribute has been set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	protected boolean dayESet;

	/**
	 * The default value of the '{@link #getMonth() <em>Month</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMonth()
	 * @generated
	 * @ordered
	 */
	protected static final int MONTH_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMonth() <em>Month</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMonth()
	 * @generated
	 * @ordered
	 */
	protected int month = MONTH_EDEFAULT;

	/**
	 * This is true if the Month attribute has been set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	protected boolean monthESet;

	/**
	 * The default value of the '{@link #getYear() <em>Year</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getYear()
	 * @generated
	 * @ordered
	 */
	protected static final int YEAR_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getYear() <em>Year</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getYear()
	 * @generated
	 * @ordered
	 */
	protected int year = YEAR_EDEFAULT;

	/**
	 * This is true if the Year attribute has been set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	protected boolean yearESet;

	/**
	 * The default value of the '{@link #getShortName() <em>Short Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShortName()
	 * @generated
	 * @ordered
	 */
	protected static final String SHORT_NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getShortName() <em>Short Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShortName()
	 * @generated
	 * @ordered
	 */
	protected String shortName = SHORT_NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingRegattaImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_REGATTA;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TimingStation> getTimingStation() {
		if (timingStation == null) {
			timingStation = new EObjectContainmentWithInverseEList<TimingStation>(TimingStation.class, this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION, TimingDataInterchangePackage.TIMING_STATION__TIMING_REGATTA);
		}
		return timingStation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TimingRace> getTimingRace() {
		if (timingRace == null) {
			timingRace = new EObjectContainmentWithInverseEList<TimingRace>(TimingRace.class, this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE, TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA);
		}
		return timingRace;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<PenaltyAssessment> getPenalty() {
		if (penalty == null) {
			penalty = new EObjectContainmentEList<PenaltyAssessment>(PenaltyAssessment.class, this, TimingDataInterchangePackage.TIMING_REGATTA__PENALTY);
		}
		return penalty;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRegattaId() {
		return regattaId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRegattaId(String newRegattaId) {
		String oldRegattaId = regattaId;
		regattaId = newRegattaId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_REGATTA__REGATTA_ID, oldRegattaId, regattaId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDay() {
		return day;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDay(int newDay) {
		int oldDay = day;
		day = newDay;
		boolean oldDayESet = dayESet;
		dayESet = true;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_REGATTA__DAY, oldDay, day, !oldDayESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void unsetDay() {
		int oldDay = day;
		boolean oldDayESet = dayESet;
		day = DAY_EDEFAULT;
		dayESet = false;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.UNSET, TimingDataInterchangePackage.TIMING_REGATTA__DAY, oldDay, DAY_EDEFAULT, oldDayESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSetDay() {
		return dayESet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMonth() {
		return month;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMonth(int newMonth) {
		int oldMonth = month;
		month = newMonth;
		boolean oldMonthESet = monthESet;
		monthESet = true;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_REGATTA__MONTH, oldMonth, month, !oldMonthESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void unsetMonth() {
		int oldMonth = month;
		boolean oldMonthESet = monthESet;
		month = MONTH_EDEFAULT;
		monthESet = false;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.UNSET, TimingDataInterchangePackage.TIMING_REGATTA__MONTH, oldMonth, MONTH_EDEFAULT, oldMonthESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSetMonth() {
		return monthESet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getYear() {
		return year;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setYear(int newYear) {
		int oldYear = year;
		year = newYear;
		boolean oldYearESet = yearESet;
		yearESet = true;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_REGATTA__YEAR, oldYear, year, !oldYearESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void unsetYear() {
		int oldYear = year;
		boolean oldYearESet = yearESet;
		year = YEAR_EDEFAULT;
		yearESet = false;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.UNSET, TimingDataInterchangePackage.TIMING_REGATTA__YEAR, oldYear, YEAR_EDEFAULT, oldYearESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSetYear() {
		return yearESet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getShortName() {
		return shortName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setShortName(String newShortName) {
		String oldShortName = shortName;
		shortName = newShortName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_REGATTA__SHORT_NAME, oldShortName, shortName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getTimingStation()).basicAdd(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getTimingRace()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				return ((InternalEList<?>)getTimingStation()).basicRemove(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				return ((InternalEList<?>)getTimingRace()).basicRemove(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_REGATTA__PENALTY:
				return ((InternalEList<?>)getPenalty()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				return getTimingStation();
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				return getTimingRace();
			case TimingDataInterchangePackage.TIMING_REGATTA__PENALTY:
				return getPenalty();
			case TimingDataInterchangePackage.TIMING_REGATTA__REGATTA_ID:
				return getRegattaId();
			case TimingDataInterchangePackage.TIMING_REGATTA__DAY:
				return getDay();
			case TimingDataInterchangePackage.TIMING_REGATTA__MONTH:
				return getMonth();
			case TimingDataInterchangePackage.TIMING_REGATTA__YEAR:
				return getYear();
			case TimingDataInterchangePackage.TIMING_REGATTA__SHORT_NAME:
				return getShortName();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				getTimingStation().clear();
				getTimingStation().addAll((Collection<? extends TimingStation>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				getTimingRace().clear();
				getTimingRace().addAll((Collection<? extends TimingRace>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__PENALTY:
				getPenalty().clear();
				getPenalty().addAll((Collection<? extends PenaltyAssessment>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__REGATTA_ID:
				setRegattaId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__DAY:
				setDay((Integer)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__MONTH:
				setMonth((Integer)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__YEAR:
				setYear((Integer)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__SHORT_NAME:
				setShortName((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				getTimingStation().clear();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				getTimingRace().clear();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__PENALTY:
				getPenalty().clear();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__REGATTA_ID:
				setRegattaId(REGATTA_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__DAY:
				unsetDay();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__MONTH:
				unsetMonth();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__YEAR:
				unsetYear();
				return;
			case TimingDataInterchangePackage.TIMING_REGATTA__SHORT_NAME:
				setShortName(SHORT_NAME_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_STATION:
				return timingStation != null && !timingStation.isEmpty();
			case TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE:
				return timingRace != null && !timingRace.isEmpty();
			case TimingDataInterchangePackage.TIMING_REGATTA__PENALTY:
				return penalty != null && !penalty.isEmpty();
			case TimingDataInterchangePackage.TIMING_REGATTA__REGATTA_ID:
				return REGATTA_ID_EDEFAULT == null ? regattaId != null : !REGATTA_ID_EDEFAULT.equals(regattaId);
			case TimingDataInterchangePackage.TIMING_REGATTA__DAY:
				return isSetDay();
			case TimingDataInterchangePackage.TIMING_REGATTA__MONTH:
				return isSetMonth();
			case TimingDataInterchangePackage.TIMING_REGATTA__YEAR:
				return isSetYear();
			case TimingDataInterchangePackage.TIMING_REGATTA__SHORT_NAME:
				return SHORT_NAME_EDEFAULT == null ? shortName != null : !SHORT_NAME_EDEFAULT.equals(shortName);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (regattaId: ");
		result.append(regattaId);
		result.append(", day: ");
		if (dayESet) result.append(day); else result.append("<unset>");
		result.append(", month: ");
		if (monthESet) result.append(month); else result.append("<unset>");
		result.append(", year: ");
		if (yearESet) result.append(year); else result.append("<unset>");
		result.append(", shortName: ");
		result.append(shortName);
		result.append(')');
		return result.toString();
	}

} //TimingRegattaImpl
