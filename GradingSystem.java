import java.util.Scanner;
import java.text.DecimalFormat;

public class StudentGradingSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00"); // For 2 decimal places
        int menuChoice;

        do {
            // --- MENU ---
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Start Student Grading System");
            System.out.println("2 - Exit");
            System.out.print("Enter your choice: ");
            menuChoice = input.nextInt();
            input.nextLine(); // consume newline

            switch (menuChoice) {

                case 1:
                    // --- INPUT ---
                    System.out.print("Enter Student No.: ");
                    String studentNo = input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = input.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = input.nextLine();

                    // Grades input
                    double[] grades = new double[4];
                    int completedGrades = 0;

                    System.out.print("Enter Prelim Grade: ");
                    grades[0] = input.nextDouble();
                    if (grades[0] != 0) completedGrades++;

                    System.out.print("Enter Midterm Grade: ");
                    grades[1] = input.nextDouble();
                    if (grades[1] != 0) completedGrades++;

                    System.out.print("Enter Pre-final Grade: ");
                    grades[2] = input.nextDouble();
                    if (grades[2] != 0) completedGrades++;

                    System.out.print("Enter Final Grade: ");
                    grades[3] = input.nextDouble();
                    if (grades[3] != 0) completedGrades++;

                    // --- CALCULATIONS ---
                    double sum = 0;
                    double highest = grades[0];
                    double lowest = grades[0];

                    for (int i = 0; i < 4; i++) {
                        sum += grades[i];
                        if (grades[i] > highest) highest = grades[i];
                        if (grades[i] < lowest) lowest = grades[i];
                    }

                    double generalAverage = sum / 4;

                    // Academic grading period remark
                    String academicRemark;
                    switch (completedGrades) {
                        case 4:
                            academicRemark = "Complete!";
                            break;
                        case 3:
                        case 2:
                        case 1:
                            academicRemark = "Incomplete!";
                            break;
                        default:
                            academicRemark = "Dropped!";
                    }

                    // College rating
                    double collegeRating;
                    if (generalAverage > 100) {
                        collegeRating = -1; // Out of Range
                    } else if (generalAverage >= 98) {
                        collegeRating = 1.00;
                    } else if (generalAverage >= 95) {
                        collegeRating = 1.25;
                    } else if (generalAverage >= 92) {
                        collegeRating = 1.50;
                    } else if (generalAverage >= 89) {
                        collegeRating = 1.75;
                    } else if (generalAverage >= 86) {
                        collegeRating = 2.00;
                    } else if (generalAverage >= 83) {
                        collegeRating = 2.25;
                    } else if (generalAverage >= 80) {
                        collegeRating = 2.50;
                    } else if (generalAverage >= 77) {
                        collegeRating = 2.75;
                    } else if (generalAverage >= 75) {
                        collegeRating = 3.00;
                    } else if (generalAverage > 0) {
                        collegeRating = 5.00;
                    } else {
                        collegeRating = 0; // Dropped
                    }

                    // Final remarks
                    String finalRemark;
                    if (generalAverage >= 75) {
                        finalRemark = "Passed";
                    } else if (generalAverage > 0) {
                        finalRemark = "Failed";
                    } else {
                        finalRemark = "Dropped";
                    }

                    // --- OUTPUT ---
                    System.out.println("\n===== RESULT =====");
                    System.out.println("Student No.: " + studentNo);
                    System.out.println("Student Name: " + studentName);
                    System.out.println("Subject: " + subject);
                    System.out.println("Academic Grading Period Completed: " + completedGrades);
                    System.out.println("Remarks: " + academicRemark);
                    System.out.println("Highest Grade: " + highest);
                    System.out.println("Lowest Grade: " + lowest);
                    System.out.println("General Average: " + df.format(generalAverage));
                    if (collegeRating == -1) {
                        System.out.println("College Rating: Out of Range");
                    } else if (collegeRating == 0) {
                        System.out.println("College Rating: Dropped");
                    } else {
                        System.out.println("College Rating: " + df.format(collegeRating));
                    }
                    System.out.println("Final Remarks: " + finalRemark);
                    break;

                case 2:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid menu choice. Please select 1 or 2.");
            }

        } while (menuChoice != 2);

        input.close();
        System.out.println("Program Ended.");
    }
}
