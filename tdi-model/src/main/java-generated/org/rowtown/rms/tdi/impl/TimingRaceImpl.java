/**
 */
package org.rowtown.rms.tdi.impl;

import java.time.LocalDate;
import java.time.LocalTime;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentWithInverseEList;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.util.InternalEList;

import org.rowtown.rms.tdi.RaceStatus;
import org.rowtown.rms.tdi.ShellType;
import org.rowtown.rms.tdi.TimingDataInterchangePackage;
import org.rowtown.rms.tdi.TimingMethod;
import org.rowtown.rms.tdi.TimingRace;
import org.rowtown.rms.tdi.TimingRacingCrew;
import org.rowtown.rms.tdi.TimingRegatta;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Timing Race</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getId <em>Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getTimingRacingCrew <em>Timing Racing Crew</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getEventId <em>Event Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getStageId <em>Stage Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getRaceId <em>Race Id</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getName <em>Name</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getRaceNumber <em>Race Number</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getProgressionRule <em>Progression Rule</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getWinningTime <em>Winning Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getTimingMethod <em>Timing Method</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getStatus <em>Status</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getShellType <em>Shell Type</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getScheduledDate <em>Scheduled Date</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getScheduledTime <em>Scheduled Time</em>}</li>
 *   <li>{@link org.rowtown.rms.tdi.impl.TimingRaceImpl#getTimingRegatta <em>Timing Regatta</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TimingRaceImpl extends MinimalEObjectImpl.Container implements TimingRace {
	/**
	 * The default value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected static final String ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getId() <em>Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getId()
	 * @generated
	 * @ordered
	 */
	protected String id = ID_EDEFAULT;

	/**
	 * The cached value of the '{@link #getTimingRacingCrew() <em>Timing Racing Crew</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingRacingCrew()
	 * @generated
	 * @ordered
	 */
	protected EList<TimingRacingCrew> timingRacingCrew;

	/**
	 * The default value of the '{@link #getEventId() <em>Event Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEventId()
	 * @generated
	 * @ordered
	 */
	protected static final String EVENT_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEventId() <em>Event Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEventId()
	 * @generated
	 * @ordered
	 */
	protected String eventId = EVENT_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getStageId() <em>Stage Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStageId()
	 * @generated
	 * @ordered
	 */
	protected static final String STAGE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getStageId() <em>Stage Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStageId()
	 * @generated
	 * @ordered
	 */
	protected String stageId = STAGE_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getRaceId() <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceId()
	 * @generated
	 * @ordered
	 */
	protected static final String RACE_ID_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRaceId() <em>Race Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceId()
	 * @generated
	 * @ordered
	 */
	protected String raceId = RACE_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getRaceNumber() <em>Race Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceNumber()
	 * @generated
	 * @ordered
	 */
	protected static final String RACE_NUMBER_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRaceNumber() <em>Race Number</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRaceNumber()
	 * @generated
	 * @ordered
	 */
	protected String raceNumber = RACE_NUMBER_EDEFAULT;

	/**
	 * The default value of the '{@link #getProgressionRule() <em>Progression Rule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProgressionRule()
	 * @generated
	 * @ordered
	 */
	protected static final String PROGRESSION_RULE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getProgressionRule() <em>Progression Rule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getProgressionRule()
	 * @generated
	 * @ordered
	 */
	protected String progressionRule = PROGRESSION_RULE_EDEFAULT;

	/**
	 * The default value of the '{@link #getWinningTime() <em>Winning Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWinningTime()
	 * @generated
	 * @ordered
	 */
	protected static final long WINNING_TIME_EDEFAULT = 0L;

	/**
	 * The cached value of the '{@link #getWinningTime() <em>Winning Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWinningTime()
	 * @generated
	 * @ordered
	 */
	protected long winningTime = WINNING_TIME_EDEFAULT;

	/**
	 * This is true if the Winning Time attribute has been set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	protected boolean winningTimeESet;

	/**
	 * The default value of the '{@link #getTimingMethod() <em>Timing Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingMethod()
	 * @generated
	 * @ordered
	 */
	protected static final TimingMethod TIMING_METHOD_EDEFAULT = TimingMethod.SPLIT_FINISH;

	/**
	 * The cached value of the '{@link #getTimingMethod() <em>Timing Method</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTimingMethod()
	 * @generated
	 * @ordered
	 */
	protected TimingMethod timingMethod = TIMING_METHOD_EDEFAULT;

	/**
	 * This is true if the Timing Method attribute has been set.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	protected boolean timingMethodESet;

	/**
	 * The default value of the '{@link #getStatus() <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatus()
	 * @generated
	 * @ordered
	 */
	protected static final RaceStatus STATUS_EDEFAULT = RaceStatus.OFFICIAL;

	/**
	 * The cached value of the '{@link #getStatus() <em>Status</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatus()
	 * @generated
	 * @ordered
	 */
	protected RaceStatus status = STATUS_EDEFAULT;

	/**
	 * The default value of the '{@link #getShellType() <em>Shell Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShellType()
	 * @generated
	 * @ordered
	 */
	protected static final ShellType SHELL_TYPE_EDEFAULT = ShellType.SINGLE;

	/**
	 * The cached value of the '{@link #getShellType() <em>Shell Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShellType()
	 * @generated
	 * @ordered
	 */
	protected ShellType shellType = SHELL_TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getScheduledDate() <em>Scheduled Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScheduledDate()
	 * @generated
	 * @ordered
	 */
	protected static final LocalDate SCHEDULED_DATE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getScheduledDate() <em>Scheduled Date</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScheduledDate()
	 * @generated
	 * @ordered
	 */
	protected LocalDate scheduledDate = SCHEDULED_DATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getScheduledTime() <em>Scheduled Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScheduledTime()
	 * @generated
	 * @ordered
	 */
	protected static final LocalTime SCHEDULED_TIME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getScheduledTime() <em>Scheduled Time</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScheduledTime()
	 * @generated
	 * @ordered
	 */
	protected LocalTime scheduledTime = SCHEDULED_TIME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TimingRaceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return TimingDataInterchangePackage.Literals.TIMING_RACE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getId() {
		return id;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setId(String newId) {
		String oldId = id;
		id = newId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__ID, oldId, id));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<TimingRacingCrew> getTimingRacingCrew() {
		if (timingRacingCrew == null) {
			timingRacingCrew = new EObjectContainmentWithInverseEList<TimingRacingCrew>(TimingRacingCrew.class, this, TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW, TimingDataInterchangePackage.TIMING_RACING_CREW__TIMING_RACE);
		}
		return timingRacingCrew;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEventId() {
		return eventId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEventId(String newEventId) {
		String oldEventId = eventId;
		eventId = newEventId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__EVENT_ID, oldEventId, eventId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getStageId() {
		return stageId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStageId(String newStageId) {
		String oldStageId = stageId;
		stageId = newStageId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__STAGE_ID, oldStageId, stageId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRaceId() {
		return raceId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceId(String newRaceId) {
		String oldRaceId = raceId;
		raceId = newRaceId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__RACE_ID, oldRaceId, raceId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRaceNumber() {
		return raceNumber;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRaceNumber(String newRaceNumber) {
		String oldRaceNumber = raceNumber;
		raceNumber = newRaceNumber;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__RACE_NUMBER, oldRaceNumber, raceNumber));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getProgressionRule() {
		return progressionRule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setProgressionRule(String newProgressionRule) {
		String oldProgressionRule = progressionRule;
		progressionRule = newProgressionRule;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__PROGRESSION_RULE, oldProgressionRule, progressionRule));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public long getWinningTime() {
		return winningTime;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWinningTime(long newWinningTime) {
		long oldWinningTime = winningTime;
		winningTime = newWinningTime;
		boolean oldWinningTimeESet = winningTimeESet;
		winningTimeESet = true;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME, oldWinningTime, winningTime, !oldWinningTimeESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void unsetWinningTime() {
		long oldWinningTime = winningTime;
		boolean oldWinningTimeESet = winningTimeESet;
		winningTime = WINNING_TIME_EDEFAULT;
		winningTimeESet = false;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.UNSET, TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME, oldWinningTime, WINNING_TIME_EDEFAULT, oldWinningTimeESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSetWinningTime() {
		return winningTimeESet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingMethod getTimingMethod() {
		return timingMethod;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingMethod(TimingMethod newTimingMethod) {
		TimingMethod oldTimingMethod = timingMethod;
		timingMethod = newTimingMethod == null ? TIMING_METHOD_EDEFAULT : newTimingMethod;
		boolean oldTimingMethodESet = timingMethodESet;
		timingMethodESet = true;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD, oldTimingMethod, timingMethod, !oldTimingMethodESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void unsetTimingMethod() {
		TimingMethod oldTimingMethod = timingMethod;
		boolean oldTimingMethodESet = timingMethodESet;
		timingMethod = TIMING_METHOD_EDEFAULT;
		timingMethodESet = false;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.UNSET, TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD, oldTimingMethod, TIMING_METHOD_EDEFAULT, oldTimingMethodESet));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isSetTimingMethod() {
		return timingMethodESet;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RaceStatus getStatus() {
		return status;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setStatus(RaceStatus newStatus) {
		RaceStatus oldStatus = status;
		status = newStatus == null ? STATUS_EDEFAULT : newStatus;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__STATUS, oldStatus, status));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ShellType getShellType() {
		return shellType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setShellType(ShellType newShellType) {
		ShellType oldShellType = shellType;
		shellType = newShellType == null ? SHELL_TYPE_EDEFAULT : newShellType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__SHELL_TYPE, oldShellType, shellType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LocalDate getScheduledDate() {
		return scheduledDate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScheduledDate(LocalDate newScheduledDate) {
		LocalDate oldScheduledDate = scheduledDate;
		scheduledDate = newScheduledDate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_DATE, oldScheduledDate, scheduledDate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public LocalTime getScheduledTime() {
		return scheduledTime;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScheduledTime(LocalTime newScheduledTime) {
		LocalTime oldScheduledTime = scheduledTime;
		scheduledTime = newScheduledTime;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_TIME, oldScheduledTime, scheduledTime));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimingRegatta getTimingRegatta() {
		if (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA) return null;
		return (TimingRegatta)eInternalContainer();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetTimingRegatta(TimingRegatta newTimingRegatta, NotificationChain msgs) {
		msgs = eBasicSetContainer((InternalEObject)newTimingRegatta, TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA, msgs);
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTimingRegatta(TimingRegatta newTimingRegatta) {
		if (newTimingRegatta != eInternalContainer() || (eContainerFeatureID() != TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA && newTimingRegatta != null)) {
			if (EcoreUtil.isAncestor(this, newTimingRegatta))
				throw new IllegalArgumentException("Recursive containment not allowed for " + toString());
			NotificationChain msgs = null;
			if (eInternalContainer() != null)
				msgs = eBasicRemoveFromContainer(msgs);
			if (newTimingRegatta != null)
				msgs = ((InternalEObject)newTimingRegatta).eInverseAdd(this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE, TimingRegatta.class, msgs);
			msgs = basicSetTimingRegatta(newTimingRegatta, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA, newTimingRegatta, newTimingRegatta));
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
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				return ((InternalEList<InternalEObject>)(InternalEList<?>)getTimingRacingCrew()).basicAdd(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				if (eInternalContainer() != null)
					msgs = eBasicRemoveFromContainer(msgs);
				return basicSetTimingRegatta((TimingRegatta)otherEnd, msgs);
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
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				return ((InternalEList<?>)getTimingRacingCrew()).basicRemove(otherEnd, msgs);
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				return basicSetTimingRegatta(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eBasicRemoveFromContainerFeature(NotificationChain msgs) {
		switch (eContainerFeatureID()) {
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				return eInternalContainer().eInverseRemove(this, TimingDataInterchangePackage.TIMING_REGATTA__TIMING_RACE, TimingRegatta.class, msgs);
		}
		return super.eBasicRemoveFromContainerFeature(msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case TimingDataInterchangePackage.TIMING_RACE__ID:
				return getId();
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				return getTimingRacingCrew();
			case TimingDataInterchangePackage.TIMING_RACE__EVENT_ID:
				return getEventId();
			case TimingDataInterchangePackage.TIMING_RACE__STAGE_ID:
				return getStageId();
			case TimingDataInterchangePackage.TIMING_RACE__RACE_ID:
				return getRaceId();
			case TimingDataInterchangePackage.TIMING_RACE__NAME:
				return getName();
			case TimingDataInterchangePackage.TIMING_RACE__RACE_NUMBER:
				return getRaceNumber();
			case TimingDataInterchangePackage.TIMING_RACE__PROGRESSION_RULE:
				return getProgressionRule();
			case TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME:
				return getWinningTime();
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD:
				return getTimingMethod();
			case TimingDataInterchangePackage.TIMING_RACE__STATUS:
				return getStatus();
			case TimingDataInterchangePackage.TIMING_RACE__SHELL_TYPE:
				return getShellType();
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_DATE:
				return getScheduledDate();
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_TIME:
				return getScheduledTime();
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				return getTimingRegatta();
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
			case TimingDataInterchangePackage.TIMING_RACE__ID:
				setId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				getTimingRacingCrew().clear();
				getTimingRacingCrew().addAll((Collection<? extends TimingRacingCrew>)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__EVENT_ID:
				setEventId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__STAGE_ID:
				setStageId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__RACE_ID:
				setRaceId((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__NAME:
				setName((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__RACE_NUMBER:
				setRaceNumber((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__PROGRESSION_RULE:
				setProgressionRule((String)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME:
				setWinningTime((Long)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD:
				setTimingMethod((TimingMethod)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__STATUS:
				setStatus((RaceStatus)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SHELL_TYPE:
				setShellType((ShellType)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_DATE:
				setScheduledDate((LocalDate)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_TIME:
				setScheduledTime((LocalTime)newValue);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				setTimingRegatta((TimingRegatta)newValue);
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
			case TimingDataInterchangePackage.TIMING_RACE__ID:
				setId(ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				getTimingRacingCrew().clear();
				return;
			case TimingDataInterchangePackage.TIMING_RACE__EVENT_ID:
				setEventId(EVENT_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__STAGE_ID:
				setStageId(STAGE_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__RACE_ID:
				setRaceId(RACE_ID_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__NAME:
				setName(NAME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__RACE_NUMBER:
				setRaceNumber(RACE_NUMBER_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__PROGRESSION_RULE:
				setProgressionRule(PROGRESSION_RULE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME:
				unsetWinningTime();
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD:
				unsetTimingMethod();
				return;
			case TimingDataInterchangePackage.TIMING_RACE__STATUS:
				setStatus(STATUS_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SHELL_TYPE:
				setShellType(SHELL_TYPE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_DATE:
				setScheduledDate(SCHEDULED_DATE_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_TIME:
				setScheduledTime(SCHEDULED_TIME_EDEFAULT);
				return;
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				setTimingRegatta((TimingRegatta)null);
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
			case TimingDataInterchangePackage.TIMING_RACE__ID:
				return ID_EDEFAULT == null ? id != null : !ID_EDEFAULT.equals(id);
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_RACING_CREW:
				return timingRacingCrew != null && !timingRacingCrew.isEmpty();
			case TimingDataInterchangePackage.TIMING_RACE__EVENT_ID:
				return EVENT_ID_EDEFAULT == null ? eventId != null : !EVENT_ID_EDEFAULT.equals(eventId);
			case TimingDataInterchangePackage.TIMING_RACE__STAGE_ID:
				return STAGE_ID_EDEFAULT == null ? stageId != null : !STAGE_ID_EDEFAULT.equals(stageId);
			case TimingDataInterchangePackage.TIMING_RACE__RACE_ID:
				return RACE_ID_EDEFAULT == null ? raceId != null : !RACE_ID_EDEFAULT.equals(raceId);
			case TimingDataInterchangePackage.TIMING_RACE__NAME:
				return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
			case TimingDataInterchangePackage.TIMING_RACE__RACE_NUMBER:
				return RACE_NUMBER_EDEFAULT == null ? raceNumber != null : !RACE_NUMBER_EDEFAULT.equals(raceNumber);
			case TimingDataInterchangePackage.TIMING_RACE__PROGRESSION_RULE:
				return PROGRESSION_RULE_EDEFAULT == null ? progressionRule != null : !PROGRESSION_RULE_EDEFAULT.equals(progressionRule);
			case TimingDataInterchangePackage.TIMING_RACE__WINNING_TIME:
				return isSetWinningTime();
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_METHOD:
				return isSetTimingMethod();
			case TimingDataInterchangePackage.TIMING_RACE__STATUS:
				return status != STATUS_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_RACE__SHELL_TYPE:
				return shellType != SHELL_TYPE_EDEFAULT;
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_DATE:
				return SCHEDULED_DATE_EDEFAULT == null ? scheduledDate != null : !SCHEDULED_DATE_EDEFAULT.equals(scheduledDate);
			case TimingDataInterchangePackage.TIMING_RACE__SCHEDULED_TIME:
				return SCHEDULED_TIME_EDEFAULT == null ? scheduledTime != null : !SCHEDULED_TIME_EDEFAULT.equals(scheduledTime);
			case TimingDataInterchangePackage.TIMING_RACE__TIMING_REGATTA:
				return getTimingRegatta() != null;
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
		result.append(" (id: ");
		result.append(id);
		result.append(", eventId: ");
		result.append(eventId);
		result.append(", stageId: ");
		result.append(stageId);
		result.append(", raceId: ");
		result.append(raceId);
		result.append(", name: ");
		result.append(name);
		result.append(", raceNumber: ");
		result.append(raceNumber);
		result.append(", progressionRule: ");
		result.append(progressionRule);
		result.append(", winningTime: ");
		if (winningTimeESet) result.append(winningTime); else result.append("<unset>");
		result.append(", timingMethod: ");
		if (timingMethodESet) result.append(timingMethod); else result.append("<unset>");
		result.append(", status: ");
		result.append(status);
		result.append(", shellType: ");
		result.append(shellType);
		result.append(", scheduledDate: ");
		result.append(scheduledDate);
		result.append(", scheduledTime: ");
		result.append(scheduledTime);
		result.append(')');
		return result.toString();
	}

} //TimingRaceImpl
