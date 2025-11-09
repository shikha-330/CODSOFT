import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Step 1: Take input
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        
        int[] marks = new int[subjects];
        int totalMarks = 0;
        
        // Step 2: Take marks for each subject
        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            totalMarks += marks[i];
        }
        
        // Step 3: Calculate average percentage
        double average = (double) totalMarks / subjects;
        
        // Step 4: Determine grade
        String grade;
        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
        
        // Step 5: Display results
        System.out.println("\n---- Result ----");
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Average Percentage: " + average + "%");
        System.out.println("Grade: " + grade);
        
        sc.close();
    }
}