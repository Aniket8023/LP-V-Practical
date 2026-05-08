import java.util.Scanner;

public class BullyAlgorithm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int coordinator = n;

        System.out.println("Current Coordinator is Process P" + coordinator);

        System.out.print("Enter process which starts election: ");
        int initiator = sc.nextInt();

        System.out.println("\nElection Started by P" + initiator);

        for (int i = initiator + 1; i <= n; i++) {
            System.out.println("Election message sent from P" +
                    initiator + " to P" + i);
        }

        coordinator = n;

        System.out.println("\nProcess P" + coordinator +
                " becomes new Coordinator");

        sc.close();
    }
}

//javac BullyAlgorithm.java

//java -cp . BullyAlgorithm 
// Enter number of processes: 5
// Current Coordinator is Process P5
// Enter process which starts election: 2

// Election Started by P2

// Election message sent from P2 to P3
// Election message sent from P2 to P4
// Election message sent from P2 to P5

// Process P5 becomes new Coordinator