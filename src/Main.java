import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Calculate con = new Calculate();

        try {
            System.out.print("Enter 1st Number: ");
            con.setNum1(scan.nextInt());
            scan.nextLine();

            System.out.print("Enter Operator: ");
            con.setOperator(scan.nextLine());

            if (!con.VALID_OPERATOR.contains(con.getOperator())){System.out.println("Invalid Operator");}
            else {
                System.out.print("Enter 2nd Number: ");
                con.setNum2(scan.nextInt());

                double result = con.calculate();

                if (result == Math.floor(result)) {
                    System.out.println("Answer: " + (long) result);
                } else {
                    System.out.println("Answer: " + result);
                }
            }
        }
        catch (InputMismatchException e){
            System.out.println("That is not an integer, please try again.");
        }
        finally {
            scan.close();
        }

    }
}