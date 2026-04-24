package loanmanagement;

public class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double totalPaid;

    public LoanManager() {
    super();  // calls Loan's default constructor
    this.officerName    = "Unassigned";
    this.branchLocation = "Head Office";
    this.totalPaid      = 0.0;
}
    public LoanManager(String loanId, String loanType, double loanAmount,
                   double interestRate, int loanDuration,
                   String officerName, String branchLocation) {
    super(loanId, loanType, loanAmount, interestRate, loanDuration);
    this.officerName    = officerName;
    this.branchLocation = branchLocation;
    this.totalPaid      = 0.0;
}


    public String getOfficerName()            { return officerName; }
    public String getBranchLocation()         { return branchLocation; }
    public double getTotalPaid()              { return totalPaid; }
    public void setOfficerName(String name)   { this.officerName = name; }
    public void setBranchLocation(String loc) { this.branchLocation = loc; }

    @Override
    public double calculateInterest() {
        double monthlyRate = getInterestRate() / 100.0 / 12.0;
        return getLoanAmount() * monthlyRate * getLoanDuration();

    }

    @Override
    public double calculateMonthlyInstallment() {
        double r = getInterestRate() / 100.0 / 12.0;
        int n    = getLoanDuration();
        if (r == 0) return getLoanAmount() / n;
        double factor = Math.pow(1 + r, n);
        return getLoanAmount() * r * factor / (factor - 1);

    }

    @Override
    public boolean checkEligibility(Customer customer) {
        return validateLoanDetails() && "PENDING".equals(getLoanStatus());
    }

    @Override
    public void approveLoan() {
    if (validateLoanDetails()) {
        setLoanStatus("APPROVED");
        System.out.println("Loan " + getLoanId() + " has been APPROVED.");
    } else {
        System.out.println("Cannot approve loan. Validation failed.");
    }
}

    @Override
    public void rejectLoan(String reason) {
        setLoanStatus("REJECTED");
        System.out.println("Loan " + getLoanId() + " REJECTED. Reason: " + reason);
    }

    @Override
    public double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();

    }

    @Override
    public String generateLoanReport() {
        return "\n====== LOAN REPORT ======" +
                "\nLoan ID         : " + getLoanId() +
                "\nLoan Type       : " + getLoanType() +
                "\nPrincipal       : RWF " + getLoanAmount() +
                "\nInterest Rate   : " + getInterestRate() + "%" +
                "\nDuration        : " + getLoanDuration() + " months" +
                "\nTotal Interest  : RWF " + calculateInterest() +
                "\nTotal Repayment : RWF " + calculateTotalRepayment() +
                "\nMonthly Payment : RWF " + calculateMonthlyInstallment() +
                "\nStatus          : " + getLoanStatus() +
                "\nOfficer         : " + officerName +
                "\nBranch          : " + branchLocation +
                "\n=========================";
    }
    @Override
    public boolean validateLoanDetails() {
        if (getLoanId() == null || getLoanId().isBlank()) return false;
        if (getLoanAmount() <= 0)                         return false;
        if (getInterestRate() < 0)                        return false;
        if (getLoanDuration() <= 0)                       return false;
        return true;
    }

    @Override
    public boolean processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount.");
            return false;
        }
        if (!"APPROVED".equals(getLoanStatus())) {
            System.out.println("Loan must be APPROVED before payments.");
            return false;
        }
        totalPaid += amount;
        System.out.printf("Payment of RWF %.2f processed. Remaining: RWF %.2f%n",
                amount, calculateRemainingBalance());
        return true;
    }

    @Override
    public double calculateRemainingBalance() {
        return Math.max(0, calculateTotalRepayment() - totalPaid);
    }

    @Override
    public String generatePaymentReceipt() {
        return "\n------ PAYMENT RECEIPT ------" +
                "\nLoan ID         : " + getLoanId() +
                "\nTotal Repayment : RWF " + calculateTotalRepayment() +
                "\nTotal Paid      : RWF " + totalPaid +
                "\nRemaining Bal.  : RWF " + calculateRemainingBalance() +
                "\nLoan Status     : " + getLoanStatus() +
                "\n-----------------------------";
    }
    @Override
    public String toString() {
        return super.toString() +
                "\nOfficer  : " + officerName +
                "\nBranch   : " + branchLocation;
    }
}
