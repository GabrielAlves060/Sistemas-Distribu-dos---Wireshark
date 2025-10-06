import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClienteUDP {
    public static void main(String[] args) {
        String servidor = "localhost";
        int porta = 12345;

        try (DatagramSocket socket = new DatagramSocket();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Digite o valor em reais: ");
            double valor = sc.nextDouble();
            System.out.print("Digite a moeda (ex: USD, EUR): ");
            String moeda = sc.next();

            String mensagem = valor + ";" + moeda;
            byte[] buffer = mensagem.getBytes();

            // Envia pacote para o servidor
            InetAddress endereco = InetAddress.getByName(servidor);
            DatagramPacket request = new DatagramPacket(buffer, buffer.length, endereco, porta);
            socket.send(request);

            // Recebe resposta
            byte[] respBuffer = new byte[1024];
            DatagramPacket resposta = new DatagramPacket(respBuffer, respBuffer.length);
            socket.receive(resposta);

            String respostaStr = new String(resposta.getData(), 0, resposta.getLength());
            System.out.println("Resposta do servidor: " + respostaStr);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
