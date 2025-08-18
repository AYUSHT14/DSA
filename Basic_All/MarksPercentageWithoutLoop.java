// import java.util.Scanner;
// public class MarksPercentage {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int totalSub = 5;  // Assuming total marks for 5 subjects is 500
//         int totalMarks = 0;
//             for(int i=1;i<=totalSub;i++){  //for this question you go for my loop section then ypu will clearly know about whis for loop
//                 System.out.println("Enter the Marks for Subject " + i + ":"); // Prompt for marks input
//                 int marks = sc.nextInt(); // Read marks for each subject
//                 totalMarks += marks;  // Add marks to total
//             }
//             double marksPercentage = (totalMarks / (totalSub * 100.0)) * 100; // Calculate percentage
//             System.out.println("Total Marks: " + totalMarks);
//             System.out.println("Percentage: " + marksPercentage + "%");
//     }
    
// }

//For your knowledge please do this and for now ignore upperpart portion...

import java.util.Scanner;

public class MarksPercentageWithoutLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking marks for 5 subjects separately
        System.out.print("Enter marks for Subject 1: ");
        int s1 = sc.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int s2 = sc.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int s3 = sc.nextInt();
        System.out.print("Enter marks for Subject 4: ");
        int s4 = sc.nextInt();
        System.out.print("Enter marks for Subject 5: ");
        int s5 = sc.nextInt();

        // Total Marks (Assuming each subject is out of 100)
        int totalMarks = s1 + s2 + s3 + s4 + s5;

        // Calculate Percentage
        double percentage = (totalMarks / 500.0) * 100;

        // Output
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Percentage = " + percentage + "%");
    }
}


