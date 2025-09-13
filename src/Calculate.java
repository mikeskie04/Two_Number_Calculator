import java.util.Set;

public class Calculate {

    private double num1;
    private double num2;
    private String operator;
    public static final Set<String> VALID_OPERATOR = Set.of("+","-","/","*");

    public double getNum1() {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2(double num2) {
        this.num2 = num2;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator){
        this.operator = operator;
    }

    public double calculate(){

        switch (operator) {
            case "+": return addition();
            case "-": return subtract();
            case "*": return multiply();
            case "/": return division();
            default:
                return Double.NaN;
        }
    }

    public double addition(){
        return getNum1() + getNum2();
    }
    public double subtract(){
        return getNum1() - getNum2();
    }
    public double multiply(){
        return getNum1() * getNum2();
    }
    public double division(){
        if (getNum2() == 0) {
            System.out.println("Cannot divide by zero");
            return Double.NaN;
        }
        return getNum1() / getNum2();
    }
}
