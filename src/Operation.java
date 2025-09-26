public class Operation {
    private double numOne;
    private double numTwo;
    private String operator;
    private double result;

    public Operation(double numOne, double numTwo, String operator, double result) {
        this.numOne = numOne;
        this.numTwo = numTwo;
        this.operator = operator;
        this.result = result;
    }

    public Operation() {}

    public double getNumOne() { return numOne; }
    public void setNumOne(double numOne) { this.numOne = numOne; }

    public double getNumTwo() { return numTwo; }
    public void setNumTwo(double numTwo) { this.numTwo = numTwo; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }

    public double calculate() {
        switch (operator) {
            case "+": return numOne + numTwo;
            case "-": return numOne - numTwo;
            case "*": return numOne * numTwo;
            case "/": return numTwo != 0 ? numOne / numTwo : Double.NaN;
            default: return Double.NaN;
        }
    }

    @Override
    public String toString() {
        return numOne + " " + operator + " " + numTwo + " = " + result;
    }
}
