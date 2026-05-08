import java.rmi.*;

public class AddClient {

    public static void main(String[] args) {

        try {

            AddServerIntf obj = (AddServerIntf) Naming.lookup("rmi://localhost/AddServer");

            int result = obj.add(10, 20);

            System.out.println("Addition = " + result);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

// 1] Compile Again
//             javac *.java
// 2] IMPORTANT COMMAND ⚠️

//              start rmiregistry -J-Djava.class.path=.

//         Isse registry ko current folder ki .class files mil jayengi.

// 3] Server Run Karo

//      New terminal:

//              java -cp . AddServer

//      Expected output:

//              Server Started...

// 4] Client Run Karo

//          New terminal:

//               java -cp . AddClient

//            Output:

//            Addition = 30

// for deleting class: del *.class