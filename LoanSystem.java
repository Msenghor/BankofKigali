package loanmanagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LoanSystem {

    private static final List<Customer>    customers  = new ArrayList<>();
    private static final List<LoanManager> loans      = new ArrayList<>();
    private static final List<Repayment>   repayments = new ArrayList<>();
    private static final Scanner           sc         = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": registerCustomer(); break;
                case "2": createLoan();       break;
                case "3": approveLoan();      break;
                case "4": makePayment();      break;
                case "5": viewLoanDetails();  break;
                case "6": viewRepayments();   break;
                case "7": listAllLoans();     break;
                case "8": listAllCustomers(); break;
                case "0":
                    System.out.println("\nThank you for using Bank of Kigali LMS. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("ERROR: Invalid option. Please enter 0-8.");
            }
        }
        sc.close();
    }

    // ── 1. Register Customer ─────────────────────────────────────────────────
    private static void registerCustomer() {
        System.out.println("\n--- REGISTER NEW CUSTOMER ---");

        String customerId = promptValidated(
                "Customer ID (e.g. C001): ",
                InputValidator::validateCustomerId);

        String name = promptNonEmpty("Full Name: ", "Customer Name");

        String nationalId = promptValidated(
                "National ID (16 digits): ",
                InputValidator::validateNationalId);

        String phone = promptValidated(
                "Phone Number (e.g. 0781234567): ",
                InputValidator::validatePhoneNumber);

        Customer customer = new Customer(
                customerId.toUpperCase(), name, nationalId, phone);
        customers.add(customer);
        InputValidator.registerCustomerId(customerId);

        System.out.println("\nCustomer registered successfully!");
        System.out.println(customer);
    }

    // ── 2. Create Loan ───────────────────────────────────────────────────────
    private static void createLoan() {
        System.out.println("\n--- CREATE NEW LOAN ---");

        if (customers.isEmpty()) {
            System.out.println("No customers found. Please register a customer first!");
            return;
        }

        LoanFactory.printAvailableLoanTypes();
        String loanType = promptValidated(
                "Loan Type: ", InputValidator::validateLoanType);

        String loanId = promptValidated(
                "Loan ID (e.g. LN0001): ", InputValidator::validateLoanId);

        String rawAmount = promptValidated(
                "Loan Amount (RWF): ", InputValidator::validateLoanAmount);
        double loanAmount = Double.parseDouble(rawAmount.trim());

        String rawRate = promptValidated(
                "Annual Interest Rate (%): ", InputValidator::validateInterestRate);
        double rate = Double.parseDouble(rawRate.trim());

        String rawDur = promptValidated(
                "Loan Duration (months): ",
                raw -> InputValidator.validatePositiveInt(raw, "Duration"));
        int duration = Integer.parseInt(rawDur.trim());

        String officer  = promptNonEmpty("Officer Name: ", "Officer Name");
        String branch   = promptNonEmpty("Branch Location: ", "Branch Location");
        String specific = promptNonEmpty(
                getSpecificLabel(loanType.toUpperCase()) + ": ",
                getSpecificLabel(loanType.toUpperCase()));

        LoanManager loan = LoanFactory.createLoan(
                loanType, loanId.toUpperCase(), loanAmount,
                rate, duration, officer, branch, specific);

        if (loan == null) {
            System.out.println("Loan could not be created. Please try again.");
            return;
        }

        loans.add(loan);
        InputValidator.registerLoanId(loanId);

        System.out.println("\nLoan created successfully!");
        System.out.println(loan);
        System.out.printf("Monthly Installment : RWF %.2f%n",
                loan.calculateMonthlyInstallment());
        System.out.printf("Total Repayment     : RWF %.2f%n",
                loan.calculateTotalRepayment());
    }

    // ── 3. Approve Loan ──────────────────────────────────────────────────────
    private static void approveLoan() {
        System.out.println("\n--- APPROVE / REJECT LOAN ---");
        LoanManager loan = findLoanById("Enter Loan ID: ");
        if (loan == null) return;

        if (!"PENDING".equals(loan.getLoanStatus())) {
            System.out.println("Loan is already " + loan.getLoanStatus());
            return;
        }

        Customer customer = customers.isEmpty()
                ? new Customer() : customers.get(0);
        System.out.println("Eligible: " + loan.checkEligibility(customer));
        System.out.print("Decision [APPROVE / REJECT]: ");
        String decision = sc.nextLine().trim().toUpperCase();

        if ("APPROVE".equals(decision)) {
            loan.approveLoan();
        } else if ("REJECT".equals(decision)) {
            System.out.print("Rejection reason: ");
            String reason = sc.nextLine().trim();
            if (reason.isEmpty()) reason = "No reason given";
            loan.rejectLoan(reason);
        } else {
            System.out.println("ERROR: Enter APPROVE or REJECT.");
        }
    }

    // ── 4. Make Payment ──────────────────────────────────────────────────────
    private static void makePayment() {
        System.out.println("\n--- MAKE PAYMENT ---");
        LoanManager loan = findLoanById("Enter Loan ID: ");
        if (loan == null) return;

        System.out.printf("Remaining Balance: RWF %.2f%n",
                loan.calculateRemainingBalance());

        String rawAmt = promptValidated(
                "Payment Amount (RWF): ",
                raw -> InputValidator.validatePositiveDouble(raw, "Payment Amount"));
        double amount = Double.parseDouble(rawAmt.trim());

        boolean success = loan.processPayment(amount);
        if (success) {
            String payId = "PAY" + String.format("%03d", repayments.size() + 1);
            Repayment rep = new Repayment(payId, loan, amount, LocalDate.now());
            repayments.add(rep);
            System.out.println(rep);
            System.out.println(loan.generatePaymentReceipt());
        }
    }

    // ── 5. View Loan Details ─────────────────────────────────────────────────
    private static void viewLoanDetails() {
        System.out.println("\n--- LOAN DETAILS ---");
        LoanManager loan = findLoanById("Enter Loan ID: ");
        if (loan == null) return;
        System.out.println(loan);
        System.out.println(loan.generateLoanReport());
    }

    // ── 6. View Repayments ───────────────────────────────────────────────────
    private static void viewRepayments() {
        System.out.println("\n--- REPAYMENTS ---");
        LoanManager loan = findLoanById("Enter Loan ID: ");
        if (loan == null) return;

        boolean found = false;
        for (Repayment r : repayments) {
            if (r.getLoan() != null &&
                    r.getLoan().getLoanId().equals(loan.getLoanId())) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No repayments found for loan " + loan.getLoanId());
        }
    }

    // ── 7. List All Loans ────────────────────────────────────────────────────
    private static void listAllLoans() {
        System.out.println("\n--- ALL LOANS ---");
        if (loans.isEmpty()) {
            System.out.println("No loans registered yet.");
            return;
        }
        System.out.printf("%-10s %-15s %15s %8s %10s%n",
                "Loan ID", "Type", "Amount (RWF)", "Rate%", "Status");
        System.out.println("-".repeat(60));
        for (LoanManager l : loans) {
            System.out.printf("%-10s %-15s %,15.2f %7.2f%%  %s%n",
                    l.getLoanId(), l.getLoanType(),
                    l.getLoanAmount(), l.getInterestRate(),
                    l.getLoanStatus());
        }
    }

    // ── 8. List All Customers ────────────────────────────────────────────────
    private static void listAllCustomers() {
        System.out.println("\n--- ALL CUSTOMERS ---");
        if (customers.isEmpty()) {
            System.out.println("No customers registered yet.");
            return;
        }
        System.out.printf("%-8s %-25s %-18s %-12s%n",
                "ID", "Name", "National ID", "Phone");
        System.out.println("-".repeat(65));
        for (Customer c : customers) {
            System.out.printf("%-8s %-25s %-18s %-12s%n",
                    c.getCustomerId(), c.getCustomerName(),
                    c.getNationalId(), c.getPhoneNumber());
        }
    }

    // ── Helpers ──────────────────────────────────────────────────────────────
    private static LoanManager findLoanById(String prompt) {
        System.out.print(prompt);
        String id = sc.nextLine().trim().toUpperCase();
        for (LoanManager l : loans) {
            if (l.getLoanId().equals(id)) return l;
        }
        System.out.println("ERROR: Loan '" + id + "' not found.");
        return null;
    }

    private static String promptValidated(String prompt,
                                          java.util.function.Function<String, String> validator) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine();
            String error = validator.apply(input);
            if (error == null) return input;
            System.out.println(error);
        }
    }

    private static String promptNonEmpty(String prompt, String fieldName) {
        return promptValidated(prompt,
                raw -> InputValidator.validateNonEmpty(raw, fieldName));
    }

    private static String getSpecificLabel(String loanType) {
        switch (loanType) {
            case "PERSONAL":     return "Loan Purpose (e.g. Medical, Travel)";
            case "HOME":         return "Property Value (RWF)";
            case "CAR":          return "Vehicle Model (e.g. Toyota RAV4)";
            case "BUSINESS":     return "Business Type (SME/Corporation/Startup)";
            case "STUDENT":      return "University Name";
            case "AGRICULTURAL": return "Farm Size (hectares)";
            default:             return "Additional Details";
        }
    }

    // ── UI ────────────────────────────────────────────────────────────────────
    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   BANK OF KIGALI - LOAN MANAGEMENT LMS   ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    private static void printMainMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║         MAIN MENU            ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Register Customer        ║");
        System.out.println("║  2. Create Loan              ║");
        System.out.println("║  3. Approve / Reject Loan    ║");
        System.out.println("║  4. Make Payment             ║");
        System.out.println("║  5. View Loan Details        ║");
        System.out.println("║  6. View Repayments          ║");
        System.out.println("║  7. List All Loans           ║");
        System.out.println("║  8. List All Customers       ║");
        System.out.println("║  0. Exit                     ║");
        System.out.println("╚══════════════════════════════╝");
        System.out.print("Choose option: ");
    }


}
