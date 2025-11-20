import java.util.*;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Enter grid size n: ");
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        System.out.println("\nStep 1:\n");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int r = rand.nextInt(10) + 1;
                grid[i][j] = r * 2;           
                System.out.print(grid[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.print("\nEnter a number between 2 and 20 to highlight: ");
        int X = sc.nextInt();

        int count = 0;

        System.out.println("\nStep 2:\n");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == X) {
                    System.out.print("[" + grid[i][j] + "]\t");
                    count++;
                } else {
                    System.out.print(grid[i][j] + "\t");
                }
            }
            System.out.println();
        }

        System.out.println("\nThe number " + X + " occurred " + count + " time(s).");

        sc.close();
    }
}
