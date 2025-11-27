package FileTransferTCP;

import java.io.*;
import java.net.*;

public class FTServer {
    public static void main(String[] args) {
        final int PORT = 5000;
        final String SAVE_DIR = "ServerFiles/";

        new File(SAVE_DIR).mkdirs();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("File server running. Waiting for a client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected: " + socket.getInetAddress());

            DataInputStream dis = new DataInputStream(socket.getInputStream());
            String fileName = dis.readUTF();
            System.out.println("Receiving file: " + fileName);

            FileOutputStream fos = new FileOutputStream(SAVE_DIR + fileName);
            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = dis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            fos.close();
            dis.close();
            socket.close();

            System.out.println("File saved to " + SAVE_DIR + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
