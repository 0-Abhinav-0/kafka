// Reads stored messages

// Consumer.java
import java.io.*;

public class Consumer {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(
            new FileReader("../storage/messages.txt")
        );

        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("Consumed: " + line);
        }

        reader.close();
    }
}