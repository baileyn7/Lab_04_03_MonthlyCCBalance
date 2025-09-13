//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        double creditCardBalance = 5000;
        double interestRate = .17;
        double firstMonthInterest = creditCardBalance * interestRate;
        double firstMonthBalance = firstMonthInterest + creditCardBalance;
        double secondMonthInterest = firstMonthBalance * interestRate;
        double secondMonthBalance = secondMonthInterest + firstMonthBalance;;

        creditCardBalance = creditCardBalance + firstMonthInterest;

        System.out.println("The interest due after one month would be " + firstMonthInterest + " and your total balance would be " + creditCardBalance);

        firstMonthInterest = creditCardBalance * interestRate;

        System.out.println("The interest due after two months would be " + secondMonthInterest + " and your total balance would be " + secondMonthBalance);

    }
}