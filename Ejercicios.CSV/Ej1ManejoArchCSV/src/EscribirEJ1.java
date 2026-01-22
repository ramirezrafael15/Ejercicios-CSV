import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class EscribirEJ1 {
    public static void escribir(String path, String datos) {
        BufferedWriter bw = null;
        try {
            FileWriter fw = new FileWriter(path, true);
            bw = new BufferedWriter(fw);
            bw.write(datos);
            bw.newLine();

        } catch (IOException e) {
            System.err.println("Rafa" + e.getMessage());
            throw new RuntimeException(e);
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.out.println("Eror al cerrar fichero escritura");
                }
            }
        }
    }
}