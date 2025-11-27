package FileTransferTCP;

import java.io.*;
import java.net.*;

public class FTClient {
    public static void main(String[] args) {
        final String SERVER_IP = "127.0.0.1";
        final int PORT = 5000;
        final String FILE_PATH = "ClientFiles/sample.txt";

        try (Socket socket = new Socket(SERVER_IP, PORT)) {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                System.out.println("File not found: " + FILE_PATH);
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

            dos.writeUTF(file.getName());

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                dos.write(buffer, 0, bytesRead);
            }

            fis.close();
            dos.close();
            socket.close();

            System.out.println("File sent successfully: " + file.getName());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
