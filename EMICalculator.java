public class EMICalculator {

    public double calculateEMI(Loan loan) {

        double monthlyRate = loan.interestRate / (12 * 100);
        int months = loan.years * 12;

        double emi =
                (loan.loanAmount * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                (Math.pow(1 + monthlyRate, months) - 1);

        return emi;
    }
}