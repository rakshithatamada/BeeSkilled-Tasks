import java.util.Scanner;

public class GradeEvaluation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student marks (0 - 100): ");
        int marks = scanner.nextInt();

        String grade;

        if (marks >= 90 && marks <= 100) {
            grade = "A";
        } else if (marks >= 75) {
            grade = "B";
        } else if (marks >= 60) {
            grade = "C";
        } else if (marks >= 0) {
            grade = "Fail";
        } else {
            grade = "Invalid marks entered!";
        }

        System.out.println("Grade: " + grade);

        scanner.close();
    }
}
