import java.util.Scanner;

public class Notaker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no;

        do {
            System.out.println("Enter a number (not 0):");
            no = sc.nextInt();
        } while (no == 0);

        try {
            if (no > 0) {
                System.out.println("Number is positive");
            } else {
                throw new Exception("Negative number");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}