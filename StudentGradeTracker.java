import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Score");
            System.out.println("4. Find Highest Score");
            System.out.println("5. Find Lowest Score");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    studentNames.add(name);
                    studentMarks.add(marks);

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if (studentNames.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        System.out.println("\n----- Student Records -----");

                        for (int i = 0; i < studentNames.size(); i++) {
                            System.out.println(
                                    "Name: " + studentNames.get(i)
                                            + " | Marks: " + studentMarks.get(i)
                                            + " | Grade: " + calculateGrade(studentMarks.get(i)));
                        }
                    }
                    break;

                case 3:
                    if (studentMarks.isEmpty()) {
                        System.out.println("No data available.");
                    } else {
                        int sum = 0;

                        for (int mark : studentMarks) {
                            sum += mark;
                        }

                        double average = (double) sum / studentMarks.size();

                        System.out.printf("Average Score: %.2f\n", average);
                    }
                    break;

                case 4:
                    if (studentMarks.isEmpty()) {
                        System.out.println("No data available.");
                    } else {

                        int highest = studentMarks.get(0);
                        String topper = studentNames.get(0);

                        for (int i = 1; i < studentMarks.size(); i++) {

                            if (studentMarks.get(i) > highest) {
                                highest = studentMarks.get(i);
                                topper = studentNames.get(i);
                            }
                        }

                        System.out.println("Highest Score: " + highest);
                        System.out.println("Student: " + topper);
                    }
                    break;

                case 5:
                    if (studentMarks.isEmpty()) {
                        System.out.println("No data available.");
                    } else {

                        int lowest = studentMarks.get(0);
                        String student = studentNames.get(0);

                        for (int i = 1; i < studentMarks.size(); i++) {

                            if (studentMarks.get(i) < lowest) {
                                lowest = studentMarks.get(i);
                                student = studentNames.get(i);
                            }
                        }

                        System.out.println("Lowest Score: " + lowest);
                        System.out.println("Student: " + student);
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    public static String calculateGrade(int marks) {

        if (marks >= 90)
            return "A";

        else if (marks >= 80)
            return "B";

        else if (marks >= 70)
            return "C";

        else if (marks >= 60)
            return "D";

        else
            return "F";
    }
}
