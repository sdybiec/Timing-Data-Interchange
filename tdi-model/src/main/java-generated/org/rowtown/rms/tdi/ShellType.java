/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Shell Type</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getShellType()
 * @model
 * @generated
 */
public enum ShellType implements Enumerator {
	/**
	 * The '<em><b>Single</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SINGLE_VALUE
	 * @generated
	 * @ordered
	 */
	SINGLE(0, "single", "single"),

	/**
	 * The '<em><b>Pair With Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PAIR_WITH_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	PAIR_WITH_COXSWAIN(1, "pairWithCoxswain", "pairWithCoxswain"),

	/**
	 * The '<em><b>Pair Without Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PAIR_WITHOUT_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	PAIR_WITHOUT_COXSWAIN(2, "pairWithoutCoxswain", "pairWithoutCoxswain"),

	/**
	 * The '<em><b>Double</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DOUBLE_VALUE
	 * @generated
	 * @ordered
	 */
	DOUBLE(3, "double", "double"),

	/**
	 * The '<em><b>Four With Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FOUR_WITH_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	FOUR_WITH_COXSWAIN(4, "fourWithCoxswain", "fourWithCoxswain"),

	/**
	 * The '<em><b>Four Without Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FOUR_WITHOUT_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	FOUR_WITHOUT_COXSWAIN(5, "fourWithoutCoxswain", "fourWithoutCoxswain"),

	/**
	 * The '<em><b>Quad With Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUAD_WITH_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	QUAD_WITH_COXSWAIN(6, "quadWithCoxswain", "quadWithCoxswain"),

	/**
	 * The '<em><b>Quad Without Coxswain</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUAD_WITHOUT_COXSWAIN_VALUE
	 * @generated
	 * @ordered
	 */
	QUAD_WITHOUT_COXSWAIN(7, "quadWithoutCoxswain", "quadWithoutCoxswain"),

	/**
	 * The '<em><b>Eight</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EIGHT_VALUE
	 * @generated
	 * @ordered
	 */
	EIGHT(8, "eight", "eight"),

	/**
	 * The '<em><b>Octuple</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCTUPLE_VALUE
	 * @generated
	 * @ordered
	 */
	OCTUPLE(9, "octuple", "octuple");

	/**
	 * The '<em><b>Single</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SINGLE
	 * @model name="single"
	 * @generated
	 * @ordered
	 */
	public static final int SINGLE_VALUE = 0;

	/**
	 * The '<em><b>Pair With Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PAIR_WITH_COXSWAIN
	 * @model name="pairWithCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int PAIR_WITH_COXSWAIN_VALUE = 1;

	/**
	 * The '<em><b>Pair Without Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PAIR_WITHOUT_COXSWAIN
	 * @model name="pairWithoutCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int PAIR_WITHOUT_COXSWAIN_VALUE = 2;

	/**
	 * The '<em><b>Double</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DOUBLE
	 * @model name="double"
	 * @generated
	 * @ordered
	 */
	public static final int DOUBLE_VALUE = 3;

	/**
	 * The '<em><b>Four With Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FOUR_WITH_COXSWAIN
	 * @model name="fourWithCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int FOUR_WITH_COXSWAIN_VALUE = 4;

	/**
	 * The '<em><b>Four Without Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #FOUR_WITHOUT_COXSWAIN
	 * @model name="fourWithoutCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int FOUR_WITHOUT_COXSWAIN_VALUE = 5;

	/**
	 * The '<em><b>Quad With Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUAD_WITH_COXSWAIN
	 * @model name="quadWithCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int QUAD_WITH_COXSWAIN_VALUE = 6;

	/**
	 * The '<em><b>Quad Without Coxswain</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #QUAD_WITHOUT_COXSWAIN
	 * @model name="quadWithoutCoxswain"
	 * @generated
	 * @ordered
	 */
	public static final int QUAD_WITHOUT_COXSWAIN_VALUE = 7;

	/**
	 * The '<em><b>Eight</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EIGHT
	 * @model name="eight"
	 * @generated
	 * @ordered
	 */
	public static final int EIGHT_VALUE = 8;

	/**
	 * The '<em><b>Octuple</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #OCTUPLE
	 * @model name="octuple"
	 * @generated
	 * @ordered
	 */
	public static final int OCTUPLE_VALUE = 9;

	/**
	 * An array of all the '<em><b>Shell Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final ShellType[] VALUES_ARRAY =
		new ShellType[] {
			SINGLE,
			PAIR_WITH_COXSWAIN,
			PAIR_WITHOUT_COXSWAIN,
			DOUBLE,
			FOUR_WITH_COXSWAIN,
			FOUR_WITHOUT_COXSWAIN,
			QUAD_WITH_COXSWAIN,
			QUAD_WITHOUT_COXSWAIN,
			EIGHT,
			OCTUPLE,
		};

	/**
	 * A public read-only list of all the '<em><b>Shell Type</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<ShellType> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Shell Type</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ShellType get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ShellType result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Shell Type</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ShellType getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			ShellType result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Shell Type</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static ShellType get(int value) {
		switch (value) {
			case SINGLE_VALUE: return SINGLE;
			case PAIR_WITH_COXSWAIN_VALUE: return PAIR_WITH_COXSWAIN;
			case PAIR_WITHOUT_COXSWAIN_VALUE: return PAIR_WITHOUT_COXSWAIN;
			case DOUBLE_VALUE: return DOUBLE;
			case FOUR_WITH_COXSWAIN_VALUE: return FOUR_WITH_COXSWAIN;
			case FOUR_WITHOUT_COXSWAIN_VALUE: return FOUR_WITHOUT_COXSWAIN;
			case QUAD_WITH_COXSWAIN_VALUE: return QUAD_WITH_COXSWAIN;
			case QUAD_WITHOUT_COXSWAIN_VALUE: return QUAD_WITHOUT_COXSWAIN;
			case EIGHT_VALUE: return EIGHT;
			case OCTUPLE_VALUE: return OCTUPLE;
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
	private ShellType(int value, String name, String literal) {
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
	
} //ShellType
