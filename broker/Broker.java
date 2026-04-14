// Accept connections
// Receive messages
// Store them

// Broker.java
import java.io.*;
import java.net.*;

public class Broker {
    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(9091);
        System.out.println("Broker running on port 9091...");

        while (true) {
            Socket socket = server.accept();

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String message = in.readLine();
            System.out.println("Received: " + message);

            // Save to file (topic = default)
            FileWriter fw = new FileWriter("../storage/messages.txt", true);
            fw.write(message + "\n");
            fw.close();

            socket.close();
        }
    }
}