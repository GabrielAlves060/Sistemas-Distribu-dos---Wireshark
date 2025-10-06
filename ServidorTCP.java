import java.io.*;
import java.net.*;
import java.util.Random;

public class ServidorTCP {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(54321);
        System.out.println("Servidor TCP aguardando conexão...");

        Socket socket = serverSocket.accept();
        System.out.println("Cliente conectado!");

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String request = in.readLine();
        String[] parts = request.split(";");
        double valor = Double.parseDouble(parts[0]);
        String moeda = parts[1];

        double cotacao = 4 + new Random().nextDouble() * 2; 
        double convertido = valor / cotacao;

        String resposta = String.format("R$ %.2f = %.2f %s (cotação %.2f)", valor, convertido, moeda, cotacao);
        out.println(resposta);

        socket.close();
        serverSocket.close();
    }
}
