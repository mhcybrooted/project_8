import java.io.*;
import java.util.*;

public class FileHandler {
    
    public List<String> readInputFile(String filename) throws IOException {
        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line.trim());
            }
        }
        return lines;
    }

    public void saveOperationsToJson(List<Operation> operations, String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("[");
            for (int i = 0; i < operations.size(); i++) {
                Operation op = operations.get(i);
                writer.printf("{ \"numOne\": %.1f, \"numTwo\": %.1f, \"operator\": \"%s\", \"result\": %.1f }",
                    op.getNumOne(), op.getNumTwo(), op.getOperator(), op.getResult());
                if (i < operations.size() - 1) writer.println(",");
                else writer.println();
            }
            writer.println("]");
        }
    }

    public List<Operation> readOperationsFromJson(String filename) throws IOException {
        List<Operation> operations = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String content = reader.lines().reduce("", (a, b) -> a + b);
            content = content.replaceAll("[\\[\\]\\s]", "");
            String[] objects = content.split("\\},\\{");
            
            for (String obj : objects) {
                obj = obj.replaceAll("[{}]", "");
                String[] pairs = obj.split(",");
                
                double numOne = 0, numTwo = 0, result = 0;
                String operator = "";
                
                for (String pair : pairs) {
                    String[] keyValue = pair.split(":");
                    String key = keyValue[0].replaceAll("\"", "").trim();
                    String value = keyValue[1].replaceAll("\"", "").trim();
                    
                    switch (key) {
                        case "numOne": numOne = Double.parseDouble(value); break;
                        case "numTwo": numTwo = Double.parseDouble(value); break;
                        case "operator": operator = value; break;
                        case "result": result = Double.parseDouble(value); break;
                    }
                }
                operations.add(new Operation(numOne, numTwo, operator, result));
            }
        }
        return operations;
    }
}
