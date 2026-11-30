import java.util.Scanner;

public class practice {
    public static void main(String[] args) {

        int n = 6;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of rows you want to print: ");
        n = input.nextInt();
        int[] [] arr = new int[n][n];
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                arr[i][j] = input.nextInt();
            }
        }
        System.out.println( );


    }
}
