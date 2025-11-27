package HelloTCP;

import java.io.*;
import java.net.*;

public class HelloClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 6000);

            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);

            pw.println("Hello Server!");

            String reply = br.readLine();
            System.out.println("Server says: " + reply);

            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
