import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Leer_contarlineasCSV {
    public static void Leer(String ruta){
        BufferedReader br= null;
        int contador = 0;
        try {
            FileReader fr= new FileReader(ruta);
            br= new BufferedReader(fr);

            String linea;
            while ((linea= br.readLine())!= null){
                contador++;
            }
            System.out.println("El número total de líneas es de: " + contador);
        }catch (IOException e){
            System.err.println(e.getMessage());
        } finally {
            if (br != null){
                try {
                    br.close();
                }catch (IOException e){
                    System.out.println("ERROR, no se ha podido cerrar el archivo de lectura");
                }
            }
        }
    }
}
