// Sends messages to broker

// Producer.java
import java.io.*;
import java.net.*;

public class Producer {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 9091);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        out.println("Order #123 ready");

        socket.close();
    }
}