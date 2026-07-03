/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Penalty Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getPenaltyType()
 * @model
 * @generated
 */
public enum PenaltyType implements Enumerator {
	/**
	 * The '<em><b>Buoy Violation</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUOY_VIOLATION_VALUE
	 * @generated
	 * @ordered
	 */
	BUOY_VIOLATION(0, "buoyViolation", "buoyViolation"),

	/**
	 * The '<em><b>Bridge Arch</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BRIDGE_ARCH_VALUE
	 * @generated
	 * @ordered
	 */
	BRIDGE_ARCH(1, "bridgeArch", "bridgeArch"),

	/**
	 * The '<em><b>Non Yield</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_YIELD_VALUE
	 * @generated
	 * @ordered
	 */
	NON_YIELD(2, "nonYield", "nonYield"),

	/**
	 * The '<em><b>Poor Crossing</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POOR_CROSSING_VALUE
	 * @generated
	 * @ordered
	 */
	POOR_CROSSING(3, "poorCrossing", "poorCrossing"),

	/**
	 * The '<em><b>Travel Lane</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TRAVEL_LANE_VALUE
	 * @generated
	 * @ordered
	 */
	TRAVEL_LANE(4, "travelLane", "travelLane"),

	/**
	 * The '<em><b>Disregard For Safety</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DISREGARD_FOR_SAFETY_VALUE
	 * @generated
	 * @ordered
	 */
	DISREGARD_FOR_SAFETY(5, "disregardForSafety", "disregardForSafety"),

	/**
	 * The '<em><b>Unsportsmanlike Conduct</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNSPORTSMANLIKE_CONDUCT_VALUE
	 * @generated
	 * @ordered
	 */
	UNSPORTSMANLIKE_CONDUCT(6, "unsportsmanlikeConduct", "unsportsmanlikeConduct"),

	/**
	 * The '<em><b>Severe Collision</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SEVERE_COLLISION_VALUE
	 * @generated
	 * @ordered
	 */
	SEVERE_COLLISION(7, "severeCollision", "severeCollision"),

	/**
	 * The '<em><b>Start Order</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #START_ORDER_VALUE
	 * @generated
	 * @ordered
	 */
	START_ORDER(8, "startOrder", "startOrder");

	/**
	 * The '<em><b>Buoy Violation</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BUOY_VIOLATION
	 * @model name="buoyViolation"
	 * @generated
	 * @ordered
	 */
	public static final int BUOY_VIOLATION_VALUE = 0;

	/**
	 * The '<em><b>Bridge Arch</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BRIDGE_ARCH
	 * @model name="bridgeArch"
	 * @generated
	 * @ordered
	 */
	public static final int BRIDGE_ARCH_VALUE = 1;

	/**
	 * The '<em><b>Non Yield</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NON_YIELD
	 * @model name="nonYield"
	 * @generated
	 * @ordered
	 */
	public static final int NON_YIELD_VALUE = 2;

	/**
	 * The '<em><b>Poor Crossing</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #POOR_CROSSING
	 * @model name="poorCrossing"
	 * @generated
	 * @ordered
	 */
	public static final int POOR_CROSSING_VALUE = 3;

	/**
	 * The '<em><b>Travel Lane</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TRAVEL_LANE
	 * @model name="travelLane"
	 * @generated
	 * @ordered
	 */
	public static final int TRAVEL_LANE_VALUE = 4;

	/**
	 * The '<em><b>Disregard For Safety</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DISREGARD_FOR_SAFETY
	 * @model name="disregardForSafety"
	 * @generated
	 * @ordered
	 */
	public static final int DISREGARD_FOR_SAFETY_VALUE = 5;

	/**
	 * The '<em><b>Unsportsmanlike Conduct</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNSPORTSMANLIKE_CONDUCT
	 * @model name="unsportsmanlikeConduct"
	 * @generated
	 * @ordered
	 */
	public static final int UNSPORTSMANLIKE_CONDUCT_VALUE = 6;

	/**
	 * The '<em><b>Severe Collision</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SEVERE_COLLISION
	 * @model name="severeCollision"
	 * @generated
	 * @ordered
	 */
	public static final int SEVERE_COLLISION_VALUE = 7;

	/**
	 * The '<em><b>Start Order</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #START_ORDER
	 * @model name="startOrder"
	 * @generated
	 * @ordered
	 */
	public static final int START_ORDER_VALUE = 8;

	/**
	 * An array of all the '<em><b>Penalty Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final PenaltyType[] VALUES_ARRAY =
		new PenaltyType[] {
			BUOY_VIOLATION,
			BRIDGE_ARCH,
			NON_YIELD,
			POOR_CROSSING,
			TRAVEL_LANE,
			DISREGARD_FOR_SAFETY,
			UNSPORTSMANLIKE_CONDUCT,
			SEVERE_COLLISION,
			START_ORDER,
		};

	/**
	 * A public read-only list of all the '<em><b>Penalty Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<PenaltyType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Penalty Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PenaltyType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			PenaltyType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Penalty Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PenaltyType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			PenaltyType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Penalty Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static PenaltyType get(int value) {
		switch (value) {
			case BUOY_VIOLATION_VALUE: return BUOY_VIOLATION;
			case BRIDGE_ARCH_VALUE: return BRIDGE_ARCH;
			case NON_YIELD_VALUE: return NON_YIELD;
			case POOR_CROSSING_VALUE: return POOR_CROSSING;
			case TRAVEL_LANE_VALUE: return TRAVEL_LANE;
			case DISREGARD_FOR_SAFETY_VALUE: return DISREGARD_FOR_SAFETY;
			case UNSPORTSMANLIKE_CONDUCT_VALUE: return UNSPORTSMANLIKE_CONDUCT;
			case SEVERE_COLLISION_VALUE: return SEVERE_COLLISION;
			case START_ORDER_VALUE: return START_ORDER;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private PenaltyType(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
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
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //PenaltyType
