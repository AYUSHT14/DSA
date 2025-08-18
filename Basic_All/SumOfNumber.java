import java.util.Scanner;  //this is use for taking a input of number or anything
public class SumOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  //scan a first number....
        System.out.print("Enter First Number : ");  //then write a number there in output window
        int num1 = sc.nextInt();  //nextInt() is used to scan a integer number
        System.out.print("Enter Second Number : ");  //then write a number there in output window
        int num2 = sc.nextInt();  //nextInt() is used to scan a integer number
        int sum = num1 + num2;  //sum is used to store the sum of two numbers
        System.out.println("Sum = " + sum); //this will print the sum of two numbers
    }
}
