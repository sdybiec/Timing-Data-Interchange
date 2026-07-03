/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Capture Status</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getCaptureStatus()
 * @model
 * @generated
 */
public enum CaptureStatus implements Enumerator {
	/**
	 * The '<em><b>Expected</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXPECTED_VALUE
	 * @generated
	 * @ordered
	 */
	EXPECTED(0, "expected", "expected"),

	/**
	 * The '<em><b>Captured</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAPTURED_VALUE
	 * @generated
	 * @ordered
	 */
	CAPTURED(1, "captured", "captured"),

	/**
	 * The '<em><b>Untimed</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNTIMED_VALUE
	 * @generated
	 * @ordered
	 */
	UNTIMED(2, "untimed", "untimed"),

	/**
	 * The '<em><b>Unidentified</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNIDENTIFIED_VALUE
	 * @generated
	 * @ordered
	 */
	UNIDENTIFIED(3, "unidentified", "unidentified"),

	/**
	 * The '<em><b>Did Not Start</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DID_NOT_START_VALUE
	 * @generated
	 * @ordered
	 */
	DID_NOT_START(4, "didNotStart", "didNotStart");

	/**
	 * The '<em><b>Expected</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXPECTED
	 * @model name="expected"
	 * @generated
	 * @ordered
	 */
	public static final int EXPECTED_VALUE = 0;

	/**
	 * The '<em><b>Captured</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CAPTURED
	 * @model name="captured"
	 * @generated
	 * @ordered
	 */
	public static final int CAPTURED_VALUE = 1;

	/**
	 * The '<em><b>Untimed</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNTIMED
	 * @model name="untimed"
	 * @generated
	 * @ordered
	 */
	public static final int UNTIMED_VALUE = 2;

	/**
	 * The '<em><b>Unidentified</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #UNIDENTIFIED
	 * @model name="unidentified"
	 * @generated
	 * @ordered
	 */
	public static final int UNIDENTIFIED_VALUE = 3;

	/**
	 * The '<em><b>Did Not Start</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DID_NOT_START
	 * @model name="didNotStart"
	 * @generated
	 * @ordered
	 */
	public static final int DID_NOT_START_VALUE = 4;

	/**
	 * An array of all the '<em><b>Capture Status</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final CaptureStatus[] VALUES_ARRAY =
		new CaptureStatus[] {
			EXPECTED,
			CAPTURED,
			UNTIMED,
			UNIDENTIFIED,
			DID_NOT_START,
		};

	/**
	 * A public read-only list of all the '<em><b>Capture Status</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<CaptureStatus> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Capture Status</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CaptureStatus get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CaptureStatus result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Capture Status</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CaptureStatus getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			CaptureStatus result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Capture Status</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static CaptureStatus get(int value) {
		switch (value) {
			case EXPECTED_VALUE: return EXPECTED;
			case CAPTURED_VALUE: return CAPTURED;
			case UNTIMED_VALUE: return UNTIMED;
			case UNIDENTIFIED_VALUE: return UNIDENTIFIED;
			case DID_NOT_START_VALUE: return DID_NOT_START;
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
	private CaptureStatus(int value, String name, String literal) {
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
	
} //CaptureStatus
