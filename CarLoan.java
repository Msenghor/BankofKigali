package loanmanagement;

public class CarLoan extends LoanManager {

    private String vehicleModel;

    public CarLoan() {
        super();
        setLoanType("CAR");
        this.vehicleModel = "Unknown";
    }

    public CarLoan(String loanId, double loanAmount, double interestRate,
                   int loanDuration, String officerName,
                   String branchLocation, String vehicleModel) {
        super(loanId, "CAR", loanAmount, interestRate,
                loanDuration, officerName, branchLocation);
        this.vehicleModel = vehicleModel;
    }

    public String getVehicleModel()          { return vehicleModel; }
    public void   setVehicleModel(String vm) { this.vehicleModel = vm; }

    @Override
    public boolean checkEligibility(Customer customer) {
        // Car loans max RWF 30,000,000 and max 84 months
        return super.checkEligibility(customer)
                && getLoanAmount() <= 30_000_000
                && getLoanDuration() <= 84;
    }

    @Override
    public double calculateMonthlyInstallment() {
        return super.calculateMonthlyInstallment() * 1.05;
    }

    @Override
    public void rejectLoan(String reason) {
        System.out.println("Vehicle: " + vehicleModel + " loan rejected.");
        super.rejectLoan(reason);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nVehicle Model : " + vehicleModel;
    }

}