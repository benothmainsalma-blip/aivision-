import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class udpEchoclient {
    public  static  void main(String[] args) throws Exception{
        DatagramSocket client = new DatagramSocket();
        client.setSoTimeout(2000);
        BufferedReader clavier = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("err");
        String msg = clavier.readLine();
        byte[] donne= msg.getBytes();
        InetAddress address = InetAddress.getByName("localhost");
        DatagramPacket packetenv =new DatagramPacket(donne, donne.length,address,6000);
        client.send(packetenv);
        byte[] buffer = new byte[1024];
        DatagramPacket packetrecu = new DatagramPacket(buffer, buffer.length);
        client.receive(packetrecu);
        String rep= new String(packetrecu.getData(),0,packetrecu.getLength());
        System.out.println("reponse du serveur " + rep);
        client.close();

    }
}
