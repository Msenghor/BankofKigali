package loanmanagement;

public abstract class Loan {


    private String loanId;
    private String loanType;
    private double loanAmount;
    private double interestRate;
    private int loanDuration;
    private String loanStatus;


    public Loan() {
        this.loanId = "UNKNOWN";
        this.loanType = "GENERAL";
        this.loanAmount = 0.0;
        this.interestRate = 0.0;
        this.loanDuration = 0;
        this.loanStatus = "PENDING";
    }

    public Loan(String loanId, String loanType, double loanAmount,
                double interestRate, int loanDuration) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.loanDuration = loanDuration;
        this.loanStatus = "PENDING";
    }


    public String getLoanId() {
        return loanId;
    }

    public String getLoanType() {
        return loanType;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getLoanDuration() {
        return loanDuration;
    }

    public String getLoanStatus() {
        return loanStatus;
    }


    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public void setLoanDuration(int loanDuration) {
        this.loanDuration = loanDuration;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }

    public abstract double calculateInterest();

    public abstract double calculateMonthlyInstallment();

    public abstract boolean checkEligibility(Customer customer);

    public abstract void approveLoan();

    public abstract void rejectLoan(String reason);

    public abstract double calculateTotalRepayment();

    public abstract String generateLoanReport();

    public abstract boolean validateLoanDetails();


    @Override
    public String toString() {
        return "Loan ID: " + loanId +
                "\nLoan Type: " + loanType +
                "\nLoan Amount: RWF " + loanAmount +
                "\nInterest Rate: " + interestRate + "%" +
                "\nDuration: " + loanDuration + " months" +
                "\nStatus: " + loanStatus;
    }
}