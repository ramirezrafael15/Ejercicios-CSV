import java.io.*;
import java.util.ArrayList;

public class Combinado {
    public static void combinacion(String ruta_origen1, String ruta_origen2, String ruta_destino) {
        ArrayList<String> lineasNoRep = new ArrayList<>();

        try (BufferedReader br1 = new BufferedReader(new FileReader(ruta_origen1));
             BufferedReader br2 = new BufferedReader(new FileReader(ruta_origen2))) {

            String linea;
            while ((linea = br1.readLine()) != null) {
                if (!lineasNoRep.contains(linea)) {
                    lineasNoRep.add(linea);
                }
            }
            System.out.println("Archivo 1 leído");

            while ((linea = br2.readLine()) != null) {
                if (!lineasNoRep.contains(linea)) {
                    lineasNoRep.add(linea);
                }
            }
            System.out.println("Archivo 2 leído");
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

        try{
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta_destino))){
                for(
                String ln : lineasNoRep){
                    bw.write(ln);
                    bw.newLine();
                }
                System.out.println("La combinación de los archivos se ha realizado con éxito");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}