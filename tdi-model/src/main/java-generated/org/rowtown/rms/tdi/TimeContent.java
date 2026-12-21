/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Time Content</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getTimeContent()
 * @model
 * @generated
 */
public enum TimeContent implements Enumerator {
	/**
	 * The '<em><b>Time Of Day</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TIME_OF_DAY_VALUE
	 * @generated
	 * @ordered
	 */
	TIME_OF_DAY(0, "timeOfDay", "timeOfDay"),

	/**
	 * The '<em><b>Split Interval</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SPLIT_INTERVAL_VALUE
	 * @generated
	 * @ordered
	 */
	SPLIT_INTERVAL(1, "splitInterval", "splitInterval"),

	/**
	 * The '<em><b>Elapsed</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELAPSED_VALUE
	 * @generated
	 * @ordered
	 */
	ELAPSED(2, "elapsed", "elapsed");

	/**
	 * The '<em><b>Time Of Day</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TIME_OF_DAY
	 * @model name="timeOfDay"
	 * @generated
	 * @ordered
	 */
	public static final int TIME_OF_DAY_VALUE = 0;

	/**
	 * The '<em><b>Split Interval</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SPLIT_INTERVAL
	 * @model name="splitInterval"
	 * @generated
	 * @ordered
	 */
	public static final int SPLIT_INTERVAL_VALUE = 1;

	/**
	 * The '<em><b>Elapsed</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELAPSED
	 * @model name="elapsed"
	 * @generated
	 * @ordered
	 */
	public static final int ELAPSED_VALUE = 2;

	/**
	 * An array of all the '<em><b>Time Content</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final TimeContent[] VALUES_ARRAY =
		new TimeContent[] {
			TIME_OF_DAY,
			SPLIT_INTERVAL,
			ELAPSED,
		};

	/**
	 * A public read-only list of all the '<em><b>Time Content</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<TimeContent> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Time Content</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimeContent get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TimeContent result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Time Content</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimeContent getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TimeContent result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Time Content</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TimeContent get(int value) {
		switch (value) {
			case TIME_OF_DAY_VALUE: return TIME_OF_DAY;
			case SPLIT_INTERVAL_VALUE: return SPLIT_INTERVAL;
			case ELAPSED_VALUE: return ELAPSED;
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
	private TimeContent(int value, String name, String literal) {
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
	
} //TimeContent
