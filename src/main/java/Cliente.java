import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Cliente {

    public static void main(String[] args) {

        try (
                Socket socket = new Socket("localhost", 5002);
                BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Conectado al juego 'Adivina el número'.");

            String bienvenida = in.readLine();
            System.out.println(bienvenida);

            while (true) {
                String intento = teclado.readLine();
                out.println(intento);
                String respuesta = in.readLine();

                if (respuesta == null) {
                    break;
                }

                System.out.println(respuesta);

                if (respuesta.startsWith("CORRECTO")) {
                    System.out.println("¡Enhorabuena!");
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}