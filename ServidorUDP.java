import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Random;

public class ServidorUDP {
    public static void main(String[] args) {
        int porta = 12345;

        try (DatagramSocket socket = new DatagramSocket(porta)) {
            System.out.println("Servidor UDP aguardando na porta " + porta + "...");

            byte[] buffer = new byte[1024];

            while (true) {
                // Recebe pacote do cliente
                DatagramPacket request = new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                String mensagem = new String(request.getData(), 0, request.getLength());
                System.out.println("Mensagem recebida: " + mensagem);

                // Exemplo de mensagem: "10;USD"
                String[] partes = mensagem.split(";");
                double valor = Double.parseDouble(partes[0]);
                String moeda = partes[1];

                // Gera cotação aleatória
                Random rand = new Random();
                double cotacao = 2 + (5 - 2) * rand.nextDouble();
                double convertido = valor / cotacao;

                String resposta = String.format("R$ %.2f = %.2f %s (cotação %.2f)",
                        valor, convertido, moeda, cotacao);

                // Envia resposta para o cliente
                byte[] respBytes = resposta.getBytes();
                DatagramPacket respostaPacket = new DatagramPacket(
                        respBytes, respBytes.length,
                        request.getAddress(), request.getPort()
                );
                socket.send(respostaPacket);

                System.out.println("Resposta enviada: " + resposta);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
