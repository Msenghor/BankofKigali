package loanmanagement;

public class BusinessLoan extends LoanManager {

    private String businessType;

    public BusinessLoan() {
        super();
        setLoanType("BUSINESS");
        this.businessType = "SME";
    }

    public BusinessLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName,
                        String branchLocation, String businessType) {
        super(loanId, "BUSINESS", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.businessType = businessType;
    }

    public String getBusinessType()          { return businessType; }
    public void   setBusinessType(String bt) { this.businessType = bt; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Business loans minimum RWF 500,000
        return super.checkEligibility(customer) && getLoanAmount() >= 500_000;
    }

    @Override
    public double calculateInterest() {
        double interest = super.calculateInterest();
        return "Corporation".equalsIgnoreCase(businessType)
                ? interest * 0.85
                : interest;
    }

    @Override
    public void approveLoan() {
        System.out.println("Reviewing business type: " + businessType);
        super.approveLoan();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nBusiness Type : " + businessType;
    }

}
