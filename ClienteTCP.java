import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClienteTCP {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("192.168.100.61", 54321);

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o valor em reais: ");
        double valor = sc.nextDouble();
        sc.nextLine();
        System.out.print("Digite a moeda (ex: DOL, EUR): ");
        String moeda = sc.nextLine();

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        out.println(valor + ";" + moeda);

        String resposta = in.readLine();
        System.out.println("Resposta do servidor: " + resposta);

        socket.close();
    }
}
