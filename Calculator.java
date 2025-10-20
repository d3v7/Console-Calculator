import java.util.Scanner;

public class Calculator {

     public static float add(float num1, float num2)
     {
        return num1 + num2;
     }

     public static float subtract(float num1, float num2)
     {
        return num1 - num2;
     }

     public static float multiply(float num1, float num2)
     {
        return num1 * num2;
     }

     public static float divide(float num1, float num2)
     {
        if(num2 == 0)
        {
            System.out.println("Cannot divide by zero.");
            return Float.NaN;
        }
        return num1 / num2;
     }
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        while(true)
        {
            System.out.println("Choose Operation To Perform");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");

            int operation = input.nextInt();

            if(operation == 5)
            {
                System.out.println("Exiting........");
                break;
            }

            System.out.println("Enter first number: ");
            float num1 = input.nextFloat();

            System.out.println("Enter second number: ");
            float num2 = input.nextFloat();


            double result = 0;
            switch(operation)
            {
                case 1:
                    result = add( num1,num2);
                    break;
                case 2:
                    result = subtract(num1, num2);
                    break;
                case 3:
                    result = multiply(num1, num2);
                    break;
                case 4:
                    result = divide(num1, num2);
                    break;
                default:
                    System.out.println("Invalid Operation");    
                    continue;
            }

            System.out.println("Result: "+result+"\n");
        }
    input.close();

    }

}