import java.util.ArrayList;
import java.util.List;

public class Calculator {

    // 1. SECURITY HOTSPOT: Using a hardcoded password (even in a comment or variable)
    private String adminPassword = "password123"; 

    public int performCalculation(int a, int b, String operation) {
        if (operation.equals("divide")) {
            // 2. BUG: Potential Division by Zero
            // SonarQube will flag this because 'b' is not checked for 0
            return a / b; 
        }
        return 0;
    }

    public void processData() {
        // 3. BUG: Potential NullPointerException
        // Creating a null object and trying to call a method on it
        String input = null;
        if (input.length() > 0) { 
            System.out.println("Input is valid");
        }
    }

    public void sampleCodeSmells() {
        // 4. CODE SMELL: Unused local variable
        int tempResult = 42; 

        // 5. CODE SMELL: Empty block (Doing nothing)
        for (int i = 0; i < 5; i++) {
            // This loop does nothing and should be removed
        }
        
        // 6. CODE SMELL: Identity Conversion
        List<String> list = new ArrayList<>();
        String name = "Student";
        list.add(name.toString()); // Calling .toString() on a String is redundant
    }

    public void deadCode() {
        // 7. BUG: Dead Code (Unreachable)
        return;
        System.out.println("This will never print"); 
    }
}