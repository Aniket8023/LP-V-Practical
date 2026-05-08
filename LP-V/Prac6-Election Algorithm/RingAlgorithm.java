import java.util.Scanner;

public class RingAlgorithm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] process = new int[n];

        for (int i = 0; i < n; i++) {
            process[i] = i + 1;
        }

        System.out.print("Enter process initiating election: ");
        int initiator = sc.nextInt();

        System.out.println("\nElection message passing:");

        int max = initiator;

        int current = initiator;

        do {
            System.out.println("Process P" + current + " sends message");

            if (current > max)
                max = current;

            current++;

            if (current > n)
                current = 1;

        } while (current != initiator);

        System.out.println("\nProcess P" + max +
                " becomes Coordinator");

        sc.close();
    }
}

//javac RingAlgorithm.java

//java -cp . RingAlgorithm
// Enter number of processes: 5
// Enter process initiating election: 2

// Election message passing:
// Process P2 sends message
// Process P3 sends message
// Process P4 sends message
// Process P5 sends message
// Process P1 sends message

// Process P5 becomes Coordinator