package loanmanagement;

public class StudentLoan extends LoanManager {

    private String universityName;

    public StudentLoan() {
        super();
        setLoanType("STUDENT");
        this.universityName = "Unknown University";
    }

    public StudentLoan(String loanId, double loanAmount, double interestRate,
                       int loanDuration, String officerName,
                       String branchLocation, String universityName) {
        super(loanId, "STUDENT", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.universityName = universityName;
    }

    public String getUniversityName()          { return universityName; }
    public void   setUniversityName(String un) { this.universityName = un; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Student loans max RWF 5,000,000 and max 60 months
        return super.checkEligibility(customer)
                && getLoanAmount() <= 5_000_000
                && getLoanDuration() <= 60;
    }

    @Override
    public double calculateInterest() {
        return super.calculateInterest() * 0.80;
    }

    @Override
    public void approveLoan() {
        System.out.println("University enrollment verified: " + universityName);
        super.approveLoan();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nUniversity : " + universityName;
    }

}
