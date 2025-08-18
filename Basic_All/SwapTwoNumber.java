import java.util.Scanner;

public class SwapTwoNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create a Scanner object to read input
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Before swap: a = " + a + ", b = " + b);
        //Swapping
        int temp = a;  // Store the value of a in a temporary variable (if a=2,b=3 then temp stores 2)
        a = b;  // Assign the value of b to a (if b=3 then a=3)
        b = temp;  // Assign the value of temp (original a) to b (if temp=2 then b=2)
        System.out.println("After swap: a = " + a + ", b = " + b);//now output became(a=3,b=2);
    }
}
