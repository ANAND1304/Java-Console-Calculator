import java.util.Scanner;

public class Calculator {
    

    public static double add(double a, double b){
        return a+b;

    }
    public static double subtract(double a, double b){
        return a-b;

    }
    public static double multiply(double a, double b){
        return a*b;

    }
    public static double divide(double a, double b){
        if(b==0){
            System.out.println("Error Found! : Division by zero is not allowed.");
            return Double.NaN;

        }
        return a/b;
    }
    public static void main(String[] args){
        try (Scanner sc = new Scanner(System.in)) {
            boolean flag = true;
            
            while(flag){
                System.out.println("Choose operation: 1.Add 2.Subtract 3.Multiply 4.Divide 5.Exit");
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number between 1 and 5.");
                    sc.next(); // consume invalid input
                    continue;
                }
                int choice = sc.nextInt();
                if(choice == 5){
                    System.out.println("Exiting Calculator.");
                    break;
                }
                System.out.print("Enter first number: ");
                while (!sc.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a valid number.");
                    sc.next();
                }
                double a = sc.nextDouble();
                System.out.print("Enter second number: ");
                while (!sc.hasNextDouble()) {
                    System.out.println("Invalid input. Please enter a valid number.");
                    sc.next();
                }
                double b = sc.nextDouble();
                
                switch (choice) {
                    case 1 -> System.out.println("Result: " + add(a, b));
                    case 2 -> System.out.println("Result: " + subtract(a, b));
                    case 3 -> System.out.println("Result: " + multiply(a, b));
                    case 4 -> System.out.println("Result: " + divide(a, b));
                    default -> System.out.println("Invalid choice.");
                }
            }
        }
    }
}
