/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Timing Method</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimingMethod()
 * @model
 * @generated
 */
public enum TimingMethod implements Enumerator {
	/**
	 * The '<em><b>Split Finish</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SPLIT_FINISH_VALUE
	 * @generated
	 * @ordered
	 */
	SPLIT_FINISH(0, "splitFinish", "splitFinish"),

	/**
	 * The '<em><b>Staggered Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #STAGGERED_START_VALUE
	 * @generated
	 * @ordered
	 */
	STAGGERED_START(1, "staggeredStart", "staggeredStart"),

	/**
	 * The '<em><b>Even Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EVEN_START_VALUE
	 * @generated
	 * @ordered
	 */
	EVEN_START(2, "evenStart", "evenStart");

	/**
	 * The '<em><b>Split Finish</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SPLIT_FINISH
	 * @model name="splitFinish"
	 * @generated
	 * @ordered
	 */
	public static final int SPLIT_FINISH_VALUE = 0;

	/**
	 * The '<em><b>Staggered Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #STAGGERED_START
	 * @model name="staggeredStart"
	 * @generated
	 * @ordered
	 */
	public static final int STAGGERED_START_VALUE = 1;

	/**
	 * The '<em><b>Even Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EVEN_START
	 * @model name="evenStart"
	 * @generated
	 * @ordered
	 */
	public static final int EVEN_START_VALUE = 2;

	/**
	 * An array of all the '<em><b>Timing Method</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final TimingMethod[] VALUES_ARRAY =
		new TimingMethod[] {
			SPLIT_FINISH,
			STAGGERED_START,
			EVEN_START,
		};

	/**
	 * A public read-only list of all the '<em><b>Timing Method</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<TimingMethod> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Timing Method</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimingMethod get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TimingMethod result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Timing Method</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimingMethod getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TimingMethod result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Timing Method</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimingMethod get(int value) {
		switch (value) {
			case SPLIT_FINISH_VALUE: return SPLIT_FINISH;
			case STAGGERED_START_VALUE: return STAGGERED_START;
			case EVEN_START_VALUE: return EVEN_START;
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
	private TimingMethod(int value, String name, String literal) {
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
	
} //TimingMethod
