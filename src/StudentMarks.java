import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalMarks = 0;
        int marks;

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            marks = sc.nextInt();
            totalMarks += marks;
        }

        double average = (double) totalMarks / subjects;

        System.out.println("\n------ Result ------");
        System.out.println("Total Marks = " + totalMarks);
        System.out.println("Average Marks = " + average);

        if (average >= 90) {
            System.out.println("Grade: A+");
        } else if (average >= 75) {
            System.out.println("Grade: A");
        } else if (average >= 60) {
            System.out.println("Grade: B");
        } else if (average >= 40) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}