import java.util.*;

public class Main {
    public static void main(String[] args) {
        FileHandler fileHandler = new FileHandler();
        List<Operation> operations = new ArrayList<>();
        
        try {

            List<String> lines = fileHandler.readInputFile("input.txt");
            

            for (String line : lines) {
                try {
                    String[] parts = line.split("\\s+");
                    if (parts.length == 3) {
                        double num1 = Double.parseDouble(parts[0]);
                        String operator = parts[1];
                        double num2 = Double.parseDouble(parts[2]);
                        
                        Operation op = new Operation(num1, num2, operator, 0);
                        double result = op.calculate();
                        
                        if (!Double.isNaN(result)) {
                            op.setResult(result);
                            operations.add(op);
                        } else {
                            System.err.println("Invalid operation: " + line);
                        }
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Invalid number format in line: " + line);
                }
            }
            

            fileHandler.saveOperationsToJson(operations, "output.json");
            

            List<Operation> loadedOperations = fileHandler.readOperationsFromJson("output.json");
            

            for (Operation op : loadedOperations) {
                System.out.println(op);
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
