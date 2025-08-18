public class Print_Variables {
    public static void main(String[] args) {
        int age = 21;  //int is containing 4byte and in 4byts its contain 32bit(use for storing integer values)
        double marks = 98.2;  //double is containing 8byte and in 8byts its contain 64bit(use for storing decimal values)
        char grade = 'A';  //char is containing 2byte and in 2byts its contain 16bit(use for storing single characters)
        boolean isPass = true;  //boolean is containing 1byte and in 1byts its contain 8bit(use for storing true/false values)
        String name = "John Doe";  //String is a reference type and its contain 4byte(use for storing text)
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Pass: " + isPass);
    }
}
