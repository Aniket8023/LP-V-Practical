import java.util.Scanner;

public class BerkeleyAlgorithm {

    public static void main(String[] args) {

        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of slave clocks: ");
        n = sc.nextInt();

        int[] clocks = new int[n + 1];

        System.out.print("Enter Master Clock time: ");
        clocks[0] = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter time for Slave Clock " + i + ": ");
            clocks[i] = sc.nextInt();
        }

        int sum = 0;

        for (int i = 0; i <= n; i++) {
            sum += clocks[i];
        }

        int average = sum / (n + 1);

        System.out.println("\nSynchronized Clock Time: " + average);

        System.out.println("\nUpdated Clock Times:");

        System.out.println("Master Clock: " + average);

        for (int i = 1; i <= n; i++) {
            System.out.println("Slave Clock " + i + ": " + average);
        }

        sc.close();
    }
}

//1] javac BerkeleyAlgorithm.java

// 2] new terminal 
// java -cp . BerkeleyAlgorithm
// Enter number of slave clocks: 3
// Enter Master Clock time: 10
// Enter time for Slave Clock 1: 12
// Enter time for Slave Clock 2: 8
// Enter time for Slave Clock 3: 11

// Synchronized Clock Time: 10

// Updated Clock Times:
// Master Clock: 10
// Slave Clock 1: 10
// Slave Clock 2: 10
// Slave Clock 3: 10

//for deleting class files delete *.class

//Sir, is program me master node sab slave clocks ka time collect karta hai, average calculate karta hai aur synchronized time sab nodes ko assign karta hai according to Berkeley Clock Synchronization Algorithm.”