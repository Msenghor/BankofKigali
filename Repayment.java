package loanmanagement;

import java.time.LocalDate;

public class Repayment {

    private String      paymentId;
    private LoanManager loan;
    private double      amountPaid;
    private LocalDate   paymentDate;
    private double      remainingBalance;

    public Repayment() {
        this.paymentId        = "PAY000";
        this.loan             = null;
        this.amountPaid       = 0.0;
        this.paymentDate      = LocalDate.now();
        this.remainingBalance = 0.0;
    }

    public Repayment(String paymentId, LoanManager loan,
                     double amountPaid, LocalDate paymentDate) {
        this.paymentId        = paymentId;
        this.loan             = loan;
        this.amountPaid       = amountPaid;
        this.paymentDate      = paymentDate;
        this.remainingBalance = (loan != null)
                ? loan.calculateRemainingBalance()
                : 0.0;
    }

    public String      getPaymentId()        { return paymentId; }
    public LoanManager getLoan()             { return loan; }
    public double      getAmountPaid()       { return amountPaid; }
    public LocalDate   getPaymentDate()      { return paymentDate; }
    public double      getRemainingBalance() { return remainingBalance; }

    public void setPaymentId(String paymentId)        { this.paymentId = paymentId; }
    public void setLoan(LoanManager loan)             { this.loan = loan; }
    public void setAmountPaid(double amountPaid)      { this.amountPaid = amountPaid; }
    public void setPaymentDate(LocalDate paymentDate) { this.paymentDate = paymentDate; }

    public void updateRemainingBalance() {
        if (loan != null) {
            this.remainingBalance = loan.calculateRemainingBalance();
        }
    }

    @Override
    public String toString() {
        String loanId = (loan != null) ? loan.getLoanId() : "N/A";
        return "Payment ID      : " + paymentId +
                "\nLoan ID         : " + loanId +
                "\nAmount Paid     : RWF " + amountPaid +
                "\nPayment Date    : " + paymentDate +
                "\nRemaining Bal.  : RWF " + remainingBalance;
    }

}
