import java.util.Scanner;

public class StudentResultSystem {

    // Method to calculate percentage
    static double calculatePercentage(int totalMarks) {
        return (totalMarks / 300.0) * 100;
    }

    // Method to find grade using switch
    static String calculateGrade(double percentage) {
        int gradePoint = (int) percentage / 10;

        switch (gradePoint) {
            case 10:
            case 9:
                return "A";
            case 8:
                return "B";
            case 7:
                return "C";
            case 6:
                return "D";
            default:
                return "F";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        for (int i = 1; i <= students; i++) {

            System.out.println("\nStudent " + i);

            int totalMarks = 0;

            for (int sub = 1; sub <= 3; sub++) {

                System.out.print("Enter marks for subject " + sub + ": ");
                int marks = sc.nextInt();

                // Validation
                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid marks! Enter between 0 to 100.");
                    sub--; // repeat same subject
                    continue;
                }

                totalMarks += marks;
            }

            double percentage = calculatePercentage(totalMarks);
            String grade = calculateGrade(percentage);

            // Result output
            System.out.println("Total Marks: " + totalMarks + "/300");
            System.out.printf("Percentage: %.2f%%\n", percentage);
            System.out.println("Grade: " + grade);

            if (grade.equals("F")) {
                System.out.println("Result: FAIL");
            } else {
                System.out.println("Result: PASS");
            }
        }

        sc.close();
    }
}
