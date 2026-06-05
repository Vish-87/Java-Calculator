import java.util.Scanner;
class Calculator{
    public static void main(String[] args){

        // Create a scanner object to get input from the user
        Scanner in = new Scanner(System.in);

        // Variable to store result
        int ans = 0;

         
         
        // Keep the calculator running until user exits
        while(true){
            // Getting the operator from the User
            System.out.println("Enter the operand: ");
            char op = in.next().trim().charAt(0); // removes spaces and only takes first character

            // Checking if the operators are valid
            if(op == '+' || op == '-'|| op == '*' || op == '/' || op == '%'){

            // Getting the two numbers
            System.out.println("Enter the two numbers: ");
            int num1 = in.nextInt();
            int num2 = in.nextInt();

            // Performing calculation based on operator
            if(op == '+'){
                ans = num1 + num2;
            }
            if(op == '-'){
                ans = num1 - num2;
            }
            if(op == '*'){
                ans = num1 * num2;
            }
            if(op == '/'){

                // prevents division by 0
                if(num2 !=0){
                    ans = num1 / num2;
                }
                else{
                    System.out.println("Error!!!");
                    continue;
                }
            }
            if(op == '%'){
                ans = num1 % num2;
            }
             
            System.out.println("Result = " + ans);
        }
            // Exit Calculator
            else if(op == 'x' || op == 'X'){
                System.out.println("Calculator Closed");
                break;
            }

            // Handles invalid Input
            else{
                System.out.println("Wrong Operation !!!!");
            }
            

        }
         
    }
}
