import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class EscribirCSV {
    public static void escribir (String path){
        BufferedWriter bw = null;
        try{
            FileWriter fw = new FileWriter(path, true);
            bw = new BufferedWriter(fw);

            Scanner sc = new Scanner(System.in);
            System.out.println("Ingresa: nombre, edad y ciudad");
            String contenido;

            while(true){
                contenido = sc.nextLine();
                if (contenido.equalsIgnoreCase("end")){
                    break;
                }
                bw.write(contenido);
                bw.newLine();
            }

            System.out.println("Los datos se han guardado correctamente");

        } catch (IOException e) {
            System.err.println("ERROR AL GUARDAR EL FICHERO");
        }finally {
            if (bw != null){
                try{
                    bw.close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
        }
    }
}
