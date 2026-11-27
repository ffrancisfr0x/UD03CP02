import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5002)) {

            System.out.println("Servidor 'Adivina el número' en puerto 5002");

            while (true) {
                Socket cliente = serverSocket.accept();

                int numeroSecreto = new Random().nextInt(100) + 1;
                int intentos = 0;

                System.out.println("Nuevo cliente. Número secreto: " + numeroSecreto);

                try (
                        BufferedReader in = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                        PrintWriter out = new PrintWriter(cliente.getOutputStream(), true)) {

                    out.println("He pensado un número entre 1 y 100. Adivínalo.");

                    String linea;

                    while ((linea = in.readLine()) != null) {
                        try {
                            int numero = Integer.parseInt(linea);
                            intentos++;

                            if (numero < numeroSecreto) {
                                out.println("MAYOR");

                            } else if (numero > numeroSecreto) {
                                out.println("MENOR");

                            } else {
                                out.println("CORRECTO " + intentos);
                                System.out.println("Cliente acertó en " + intentos + " intentos.");

                                break;
                            }

                        } catch (NumberFormatException e) {
                            out.println("ERROR");
                        }
                    }
                }

                cliente.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}