package loanmanagement;

public class AgriculturalLoan extends LoanManager {

    private double farmSize;  // in hectares

    public AgriculturalLoan() {
        super();
        setLoanType("AGRICULTURAL");
        this.farmSize = 0.0;
    }

    public AgriculturalLoan(String loanId, double loanAmount, double interestRate,
                            int loanDuration, String officerName,
                            String branchLocation, double farmSize) {
        super(loanId, "AGRICULTURAL", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.farmSize = farmSize;
    }

    public double getFarmSize()          { return farmSize; }
    public void   setFarmSize(double fs) { this.farmSize = fs; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Farm must be at least 0.5 hectares
        return super.checkEligibility(customer) && farmSize >= 0.5;
    }

    @Override
    public double calculateInterest() {
        return super.calculateInterest() * 0.75;
    }

    @Override
    public void approveLoan() {
        System.out.println("Farm size verified: " + farmSize + " hectares");
        super.approveLoan();
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nFarm Size : " + farmSize + " hectares";
    }

}
