public class ViewLoan {

    public void displayLoan(Loan loan, double emi) {

        System.out.println("\n------ Loan Details ------");
        System.out.println("Customer Name : " + loan.customerName);
        System.out.println("Loan Amount   : " + loan.loanAmount);
        System.out.println("Interest Rate : " + loan.interestRate + "%");
        System.out.println("Loan Period   : " + loan.years + " Years");
        System.out.printf("Monthly EMI   : %.2f\n", emi);
    }
}