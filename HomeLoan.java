package loanmanagement;

public class HomeLoan extends LoanManager {

    private double propertyValue;

    public HomeLoan() {
        super();
        setLoanType("HOME");
        this.propertyValue = 0.0;
    }

    public HomeLoan(String loanId, double loanAmount, double interestRate,
                    int loanDuration, String officerName,
                    String branchLocation, double propertyValue) {
        super(loanId, "HOME", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.propertyValue = propertyValue;
    }

    public double getPropertyValue()          { return propertyValue; }
    public void   setPropertyValue(double pv) { this.propertyValue = pv; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Loan cannot exceed 80% of property value
        double ltv = getLoanAmount() / propertyValue;
        return super.checkEligibility(customer) && ltv <= 0.80;
    }

    @Override
    public double calculateInterest() {
        return super.calculateInterest() * 0.90;
    }

    @Override
    public void approveLoan() {
        System.out.println("Property value verified: RWF " + propertyValue);
        super.approveLoan();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nProperty Value : RWF " + propertyValue;
    }
}