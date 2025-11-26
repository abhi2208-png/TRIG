import java.net.*;
import java.util.Scanner;

public class client {
    public static void main(String[] args) throws Exception {
        DatagramSocket udpSocket = new DatagramSocket();
        InetAddress serverAddress = InetAddress.getByName("localhost");
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter function (sin/cos/tan) and angle (e.g., sin 30) ");
        String trigRequest = inputScanner.nextLine();

        byte[] sendBuffer=trigRequest.getBytes();
        byte[] receiveBuffer = new byte[1024];

        DatagramPacket sendPacket=new DatagramPacket(
            sendBuffer, sendBuffer.length, serverAddress, 9877
        );
        udpSocket.send(sendPacket);

        DatagramPacket receivePacket= new DatagramPacket(receiveBuffer, receiveBuffer.length);
        udpSocket.receive(receivePacket);

        String serverReply= new String(receivePacket.getData()).trim();
        System.out.println("Server Reply:"+ serverReply);

        udpSocket.close();
        inputScanner.close();
    }
}