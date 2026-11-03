import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        double avg;

        System.out.println("Enter 5 Subject Marks:");

        for(int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
            total = total + marks[i];
        }

        avg = total / 5.0;

        System.out.println("Total Marks = " + total);
        System.out.println("Average = " + avg);

        if(avg >= 90) {
            System.out.println("Grade A");
        }
        else if(avg >= 75) {
            System.out.println("Grade B");
        }
        else if(avg >= 60) {
            System.out.println("Grade C");
        }
        else if(avg >= 40) {
            System.out.println("Grade D");
        }
        else {
            System.out.println("Fail");
        }

        sc.close();
    }
}