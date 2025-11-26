

import java.net.*;
import java.lang.Math;

public class server {

    public static void main(String[] args) throws Exception {

        DatagramSocket udp_socket= new DatagramSocket(9877);
        byte[] receive_buffer= new byte[1024];
        byte[] send_buffer;

        System.out.println(" Trigonometry UDP Server is on... Waiting for request");

        while (true) {
            DatagramPacket receive_packet = new DatagramPacket(receive_buffer, receive_buffer.length);
            udp_socket.receive(receive_packet);

            String client_message = new String(receive_packet.getData()).trim();
            String[] parts = client_message.split(" ");

            String trig_function =parts[0].toLowerCase();
            double angle_degrees = Double.parseDouble(parts[1]);
            double angle_radians =Math.toRadians(angle_degrees);

            double result_value = 0;
            switch (trig_function) {
                case "sin":
                    result_value = Math.sin(angle_radians);
                    break;
                case "cos":
                    result_value = Math.cos(angle_radians);
                    break;
                case "tan":
                    result_value= Math.tan(angle_radians);
                    break;
                default:
                    result_value = Double.NaN;
            }

            String response_message= "Here your result for " + trig_function + "(" + angle_degrees + ") = " + result_value;
            send_buffer = response_message.getBytes();

            InetAddress client_address= receive_packet.getAddress();
            int client_port = receive_packet.getPort();

            DatagramPacket send_packet =new DatagramPacket(send_buffer, send_buffer.length, client_address, client_port);
            udp_socket.send(send_packet);

            System.out.println(" Processed request from " + client_address + ":" + client_port);
        }
    }
}
