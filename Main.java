import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Compound Calculator");
        System.out.print("Enter your invest amount :  ");
        double invest_amount = scanner.nextDouble();

        System.out.print("Enter Annual interest rate : ");
        double interest_rate = scanner.nextDouble();

        System.out.print("How many years : ");
        double years = scanner.nextDouble();

        //Logic

        double result = invest_amount * Math.pow((1 + (interest_rate / 100)) , years) - invest_amount;
        double Final_balance = invest_amount + result;

        System.out.printf("Total Interest : %.2f \n",result);
        System.out.printf("Total Balance : %.2f ",Final_balance);
    }
}