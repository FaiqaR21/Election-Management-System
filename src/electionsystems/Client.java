package electionsystems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.JOptionPane;

public class Client {
    public static Socket socket;
 public static PrintWriter out;
 public static BufferedReader in;
    public static void connectToServer() {
 try {
 socket = new Socket("192.168.100.80", 4444);
 out = new PrintWriter(socket.getOutputStream(), true);
 in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
 JOptionPane.showMessageDialog(null,"Connected to server successfully.\n");
 } catch (IOException e) {
 JOptionPane.showMessageDialog(null, "Error connecting to server: " + e.getMessage(),
 "Connection Error", JOptionPane.ERROR_MESSAGE);
 System.exit(1);
 }
 }
    public static void closeConnection(){
        try{
        socket.close();
        }
        catch(IOException e){
            JOptionPane.showMessageDialog(null, "Error " + e.getMessage(),
 "Connection Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
