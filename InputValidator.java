package loanmanagement;

import java.util.HashSet;
import java.util.Set;

public class InputValidator {

    private static final Set<String> USED_LOAN_IDS     = new HashSet<>();
    private static final Set<String> USED_CUSTOMER_IDS = new HashSet<>();

    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static String validateNonEmpty(String value, String fieldName) {
        if (isEmpty(value)) {
            return "ERROR: " + fieldName + " cannot be empty!";
        }
        return null;
    }

    public static String validatePositiveDouble(String raw, String fieldName) {
        if (isEmpty(raw)) return "ERROR: " + fieldName + " cannot be empty!";
        try {
            double val = Double.parseDouble(raw.trim());
            if (val <= 0) return "ERROR: " + fieldName + " must be positive. Got " + val;
            return null;
        } catch (NumberFormatException e) {
            return "ERROR: " + fieldName + " must be a number. '" + raw + "' is invalid!";
        }
    }

    public static String validatePositiveInt(String raw, String fieldName) {
        if (isEmpty(raw)) return "ERROR: " + fieldName + " cannot be empty!";
        try {
            int val = Integer.parseInt(raw.trim());
            if (val <= 0) return "ERROR: " + fieldName + " must be positive. Got " + val;
            return null;
        } catch (NumberFormatException e) {
            return "ERROR: " + fieldName + " must be a whole number. '" + raw + "' is invalid!";
        }
    }


    public static String validateInterestRate(String raw) {
        String error = validatePositiveDouble(raw, "Interest Rate");
        if (error != null) return error;
        double rate = Double.parseDouble(raw.trim());
        if (rate < 0.1 || rate > 50) {
            return "ERROR: Interest rate must be between 0.1% and 50%. Got " + rate + "%";
        }
        return null;
    }


    public static String validateLoanAmount(String raw) {
        String error = validatePositiveDouble(raw, "Loan Amount");
        if (error != null) return error;
        double amount = Double.parseDouble(raw.trim());
        if (amount < 1_000) {
            return "ERROR: Minimum loan amount is RWF 1,000. Got " + amount;
        }
        if (amount > 500_000_000) {
            return "ERROR: Maximum loan amount is RWF 500,000,000. Got " + amount;
        }
        return null;
    }


    public static String validatePhoneNumber(String phone) {
        if (isEmpty(phone)) return "ERROR: Phone number cannot be empty!";
        String cleaned = phone.trim();
        if (!cleaned.matches("07[2389]\\d{7}")) {
            return "ERROR: '" + phone + "' is invalid. Format: 07X-XXX-XXXX (e.g. 0781234567)";
        }
        return null;
    }


    public static String validateNationalId(String nid) {
        if (isEmpty(nid)) return "ERROR: National ID cannot be empty!";
        if (!nid.trim().matches("\\d{16}")) {
            return "ERROR: National ID must be exactly 16 digits. Got '" + nid + "'";
        }
        return null;
    }


    public static String validateLoanId(String loanId) {
        if (isEmpty(loanId)) return "ERROR: Loan ID cannot be empty!";
        String cleaned = loanId.trim().toUpperCase();
        if (!cleaned.matches("LN\\d{4,8}")) {
            return "ERROR: Loan ID must be LN followed by 4-8 digits (e.g. LN0001). Got '" + loanId + "'";
        }
        if (USED_LOAN_IDS.contains(cleaned)) {
            return "ERROR: Loan ID '" + cleaned + "' already exists. Use a unique ID!";
        }
        return null;
    }

    public static void registerLoanId(String loanId) {
        USED_LOAN_IDS.add(loanId.trim().toUpperCase());
    }


    public static String validateCustomerId(String customerId) {
        if (isEmpty(customerId)) return "ERROR: Customer ID cannot be empty!";
        String cleaned = customerId.trim().toUpperCase();
        if (!cleaned.matches("C\\d{3,6}")) {
            return "ERROR: Customer ID must be C followed by 3-6 digits (e.g. C001). Got '" + customerId + "'";
        }
        if (USED_CUSTOMER_IDS.contains(cleaned)) {
            return "ERROR: Customer ID '" + cleaned + "' already exists. Use a unique ID!";
        }
        return null;
    }

    public static void registerCustomerId(String customerId) {
        USED_CUSTOMER_IDS.add(customerId.trim().toUpperCase());
    }


    public static String validateLoanType(String loanType) {
        if (isEmpty(loanType)) return "ERROR: Loan type cannot be empty!";
        String[] validTypes = {"PERSONAL", "HOME", "CAR",
                "BUSINESS", "STUDENT", "AGRICULTURAL"};
        for (String t : validTypes) {
            if (t.equalsIgnoreCase(loanType.trim())) return null;
        }
        return "ERROR: '" + loanType + "' is invalid. " +
                "Choose: PERSONAL, HOME, CAR, BUSINESS, STUDENT, AGRICULTURAL";
    }


    public static boolean isValid(String errorMsg) {
        if (errorMsg != null) {
            System.out.println(errorMsg);
            return false;
        }
        return true;
    }

}