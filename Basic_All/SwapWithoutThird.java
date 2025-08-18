import java.util.Scanner;  //insure that in every input field question you must have to write this...
public class SwapWithoutThird {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create a Scanner object to read input
        int a = sc.nextInt();  // Read first number
        int b = sc.nextInt();  // Read second number
        System.out.println("Before swap: a = " + a + ", b = " + b);
        //Swapping without third varible
        a = a + b;  // Add both numbers and store in a(a=2 and b=3 then a = 5)
        b = a - b;  // Subtract b from the new a to get original a (b = 5-3 which is 2)
        a = a - b;  // Subtract the new b from the new a to get original b (a = 5-2 which is 3)
        System.out.println("After swap: a = " + a + ", b = " + b); //(so now a =  and b = 2)
    }
}
