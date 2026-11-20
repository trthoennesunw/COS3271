import java.util.Scanner;

public class MonthlyPaymentsAPP {

    static double computePayment(double loanAmt, double rate, int numPeriods) {

        //Convert yearly percent to a monthly decimal rate
        double interest = rate / 100.0 / 12.0;

        double denominator = Math.pow(1 + interest, numPeriods);

        return loanAmt * (interest * denominator) / (denominator - 1);

    }

    public static void main(String[] args) {

        Scanner userinput = new Scanner(System.in);
        System.out.println("Welcome to Monthly Mortgage Calculator");

        System.out.print ("\nEnter principle: ");

        double principal = userinput.nextDouble();

        System.out.print ("Enter yearly interest rate without percent: ");
        double yearlyRate = userinput.nextDouble();

        System.out.print ("Enter number of years: ");
        int c = userinput.nextInt();

        int months = c * 12;

        System.out.printf("\nThe monthly payment is $%.2f\n ", computePayment(principal,yearlyRate,months));

        userinput.close();
    }
}
