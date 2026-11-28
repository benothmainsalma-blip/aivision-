import javax.xml.crypto.Data;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class udpEchoserveur {
    public  static  void main(String[] args) throws Exception{
        DatagramSocket serveur = new DatagramSocket(6000);
        byte[] buffer= new byte[1024];
        System.out.println("serveur en attente");
        while (true){
            DatagramPacket packetrecu = new DatagramPacket(buffer, buffer.length);
            serveur.receive(packetrecu);
            String msg = new String(packetrecu.getData(),0,packetrecu.getLength());
            System.out.println("message recu "+msg);
            DatagramPacket packetenv=new DatagramPacket(packetrecu.getData(), packetrecu.getLength(),packetrecu.getAddress(),packetrecu.getPort());
            serveur.send(packetenv);
        }
    }
}
