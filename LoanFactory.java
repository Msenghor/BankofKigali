package loanmanagement;

public class LoanFactory {

    public static LoanManager createLoan(String loanType,
                                         String loanId,
                                         double loanAmount,
                                         double interestRate,
                                         int    loanDuration,
                                         String officerName,
                                         String branchLocation,
                                         String specificAttr) {

        if (loanType == null) return null;

        switch (loanType.trim().toUpperCase()) {

            case "PERSONAL":
                return new PersonalLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, specificAttr);

            case "HOME":
                double propertyValue;
                try { propertyValue = Double.parseDouble(specificAttr); }
                catch (NumberFormatException e) { propertyValue = loanAmount * 1.25; }
                return new HomeLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, propertyValue);

            case "CAR":
                return new CarLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, specificAttr);

            case "BUSINESS":
                return new BusinessLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, specificAttr);

            case "STUDENT":
                return new StudentLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, specificAttr);

            case "AGRICULTURAL":
                double farmSize;
                try { farmSize = Double.parseDouble(specificAttr); }
                catch (NumberFormatException e) { farmSize = 1.0; }
                return new AgriculturalLoan(loanId, loanAmount, interestRate,
                        loanDuration, officerName,
                        branchLocation, farmSize);

            default:
                System.out.println("ERROR: Unknown loan type '" + loanType + "'");
                return null;
        }
    }

    public static void printAvailableLoanTypes() {
        System.out.println("Available loan types:");
        System.out.println("  1. PERSONAL");
        System.out.println("  2. HOME");
        System.out.println("  3. CAR");
        System.out.println("  4. BUSINESS");
        System.out.println("  5. STUDENT");
        System.out.println("  6. AGRICULTURAL");
    }

}