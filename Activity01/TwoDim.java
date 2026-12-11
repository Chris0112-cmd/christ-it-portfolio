import java.util.Scanner;
public class TwoDim {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       char again;
       do {
           int arr[][] = new int[3][3];
           // INPUT
           for(int r=0; r<3; r++) {
               for(int c=0; c<3; c++) {
                   System.out.print("Enter number: ");
                   arr[r][c] = sc.nextInt();
               }
           }
           // DISPLAY
           System.out.println("\nArray:");
           for(int r=0; r<3; r++) {
               for(int c=0; c<3; c++) {
                   System.out.printf("%5d", arr[r][c]);
               }
               System.out.println();
           }
           // ROW SUM
           for(int r=0; r<3; r++) {
               int sum = 0;
               for(int c=0; c<3; c++) {
                   sum += arr[r][c];
               }
               System.out.println("Row Sum: " + sum);
           }
           // COLUMN SUM
           for(int c=0; c<3; c++) {
               int sum = 0;
               for(int r=0; r<3; r++) {
                   sum += arr[r][c];
               }
               System.out.println("Column Sum: " + sum);
           }
           // DIAGONAL SUM
           int d1 = 0, d2 = 0;
           for(int i=0; i<3; i++) {
               d1 += arr[i][i];
               d2 += arr[i][2-i];
           }
           System.out.println("Diagonal Sum 1: " + d1);
           System.out.println("Diagonal Sum 2: " + d2);
           // TRY AGAIN
           System.out.print("\nTry again? (Y/N): ");
           again = sc.next().charAt(0);
       } while(again == 'Y' || again == 'y');
       System.out.println("Program ended.");
       sc.close();
   }
}
