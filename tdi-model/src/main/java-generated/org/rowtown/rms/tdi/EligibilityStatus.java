/**
 */
package org.rowtown.rms.tdi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Eligibility Status</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see org.rowtown.rms.tdi.TimingDataInterchangePackage#getEligibilityStatus()
 * @model
 * @generated
 */
public enum EligibilityStatus implements Enumerator {
	/**
	 * The '<em><b>Eligible</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELIGIBLE_VALUE
	 * @generated
	 * @ordered
	 */
	ELIGIBLE(0, "eligible", "eligible"),

	/**
	 * The '<em><b>Scratched</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SCRATCHED_VALUE
	 * @generated
	 * @ordered
	 */
	SCRATCHED(1, "scratched", "scratched"),

	/**
	 * The '<em><b>Disqualified</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DISQUALIFIED_VALUE
	 * @generated
	 * @ordered
	 */
	DISQUALIFIED(2, "disqualified", "disqualified"),

	/**
	 * The '<em><b>Exhibition</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXHIBITION_VALUE
	 * @generated
	 * @ordered
	 */
	EXHIBITION(3, "exhibition", "exhibition"),

	/**
	 * The '<em><b>Excluded</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXCLUDED_VALUE
	 * @generated
	 * @ordered
	 */
	EXCLUDED(4, "excluded", "excluded");

	/**
	 * The '<em><b>Eligible</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ELIGIBLE
	 * @model name="eligible"
	 * @generated
	 * @ordered
	 */
	public static final int ELIGIBLE_VALUE = 0;

	/**
	 * The '<em><b>Scratched</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SCRATCHED
	 * @model name="scratched"
	 * @generated
	 * @ordered
	 */
	public static final int SCRATCHED_VALUE = 1;

	/**
	 * The '<em><b>Disqualified</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #DISQUALIFIED
	 * @model name="disqualified"
	 * @generated
	 * @ordered
	 */
	public static final int DISQUALIFIED_VALUE = 2;

	/**
	 * The '<em><b>Exhibition</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXHIBITION
	 * @model name="exhibition"
	 * @generated
	 * @ordered
	 */
	public static final int EXHIBITION_VALUE = 3;

	/**
	 * The '<em><b>Excluded</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EXCLUDED
	 * @model name="excluded"
	 * @generated
	 * @ordered
	 */
	public static final int EXCLUDED_VALUE = 4;

	/**
	 * An array of all the '<em><b>Eligibility Status</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final EligibilityStatus[] VALUES_ARRAY =
		new EligibilityStatus[] {
			ELIGIBLE,
			SCRATCHED,
			DISQUALIFIED,
			EXHIBITION,
			EXCLUDED,
		};

	/**
	 * A public read-only list of all the '<em><b>Eligibility Status</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<EligibilityStatus> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Eligibility Status</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EligibilityStatus get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			EligibilityStatus result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Eligibility Status</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EligibilityStatus getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			EligibilityStatus result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Eligibility Status</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static EligibilityStatus get(int value) {
		switch (value) {
			case ELIGIBLE_VALUE: return ELIGIBLE;
			case SCRATCHED_VALUE: return SCRATCHED;
			case DISQUALIFIED_VALUE: return DISQUALIFIED;
			case EXHIBITION_VALUE: return EXHIBITION;
			case EXCLUDED_VALUE: return EXCLUDED;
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
	private EligibilityStatus(int value, String name, String literal) {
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
	
} //EligibilityStatus
