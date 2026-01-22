import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerCSV {
    public static void Leer(String ruta) {
        BufferedReader br = null;
        try {
            FileReader fr = new FileReader(ruta);
            br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");

                String nombre = datos[0];
                String edad = datos[1];
                String ciudad = datos[2];

                System.out.println("Nombre: " + nombre);
                System.out.println("Edad: " + edad);
                System.out.println("Ciudad: " + ciudad);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.out.println("ERROR AL CERRAR FICHERO DE LECTURA");
                }
            }
        }
    }
}
