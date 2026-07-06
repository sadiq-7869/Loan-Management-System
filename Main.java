import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ApplyLoan apply = new ApplyLoan();
        EMICalculator emiCalculator = new EMICalculator();
        ViewLoan view = new ViewLoan();

        Loan loan = null;

        while (true) {

            System.out.println("\n===== Loan Management System =====");
            System.out.println("1. Apply Loan");
            System.out.println("2. Calculate EMI");
            System.out.println("3. View Loan Details");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    loan = apply.applyLoan();
                    System.out.println("Loan Applied Successfully.");
                    break;

                case 2:
                    if (loan != null) {
                        double emi = emiCalculator.calculateEMI(loan);
                        System.out.printf("Monthly EMI = %.2f\n", emi);
                    } else {
                        System.out.println("Apply for a loan first.");
                    }
                    break;

                case 3:
                    if (loan != null) {
                        double emi = emiCalculator.calculateEMI(loan);
                        view.displayLoan(loan, emi);
                    } else {
                        System.out.println("No Loan Details Available.");
                    }
                    break;

                case 4:
                     System.out.println("\n===== Loan Management System =====");
                     System.out.println("1. Apply Loan");
                     System.out.println("2. Calculate EMI");
                     System.out.println("3. View Loan Details");
                     System.out.println("4. Exit");
                    
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}