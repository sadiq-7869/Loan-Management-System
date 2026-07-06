public class Loan {

    String customerName;
    double loanAmount;
    double interestRate;
    int years;

    public Loan(String customerName, double loanAmount,
                double interestRate, int years) {

        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.years = years;
    }
}