package loanmanagement;

public class PersonalLoan extends LoanManager {

    private String purpose;

    public PersonalLoan() {
        super();
        setLoanType("PERSONAL");
        this.purpose = "General";
    }

    public PersonalLoan(String loanId, double loanAmount, double interestRate,
                        int loanDuration, String officerName,
                        String branchLocation, String purpose) {
        super(loanId, "PERSONAL", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.purpose = purpose;
    }

    public String getPurpose()         { return purpose; }
    public void   setPurpose(String p) { this.purpose = p; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Personal loans cannot exceed RWF 10,000,000
        return super.checkEligibility(customer) && getLoanAmount() <= 10_000_000;
    }

    @Override
    public void approveLoan() {
        System.out.println("Verifying personal loan purpose: " + purpose);
        super.approveLoan();
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() +
                "\nPurpose : " + purpose;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nPurpose : " + purpose;
        }
}
