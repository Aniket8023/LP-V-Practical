import java.util.Scanner;

public class TokenRing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        int token = 0;

        System.out.println("\nProcess Ring is:\n");

        for (int i = 0; i < n; i++) {
            System.out.print("P" + i + " ");
        }

        System.out.println("\n\nToken initially at Process P0");

        char choice;

        do {

            System.out.print("\nEnter process number requesting Critical Section: ");
            int req = sc.nextInt();

            System.out.println("\nToken passing:");

            while (token != req) {
                System.out.println("Token passed from P" + token +
                                   " to P" + ((token + 1) % n));

                token = (token + 1) % n;
            }

            System.out.println("\nProcess P" + req +
                               " has entered Critical Section");

            System.out.println("Process P" + req +
                               " is executing...");

            System.out.println("Process P" + req +
                               " has exited Critical Section");

            token = (token + 1) % n;

            System.out.println("Token passed to P" + token);

            System.out.print("\nDo you want to continue? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
    }
}


//1] javac TokenRing.java
//2] new terminal
// java -cp . TokenRing
// Enter number of processes: 4
// Process Ring is:
// P0 P1 P2 P3 
// Token initially at Process P0
// Enter process number requesting Critical Section: 2
// Token passing:
// Token passed from P0 to P1
// Token passed from P1 to P2
// Process P2 has entered Critical Section
// Process P2 is executing...
// Process P2 has exited Critical Section
// Token passed to P3
// Do you want to continue? (y/n): n


//Sir, in Token Ring algorithm only the process having the token can enter critical section. Token circulates among all processes in logical ring order which ensures mutual exclusion and prevents starvation