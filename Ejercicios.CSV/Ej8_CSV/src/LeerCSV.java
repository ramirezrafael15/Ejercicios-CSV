import java.io.*;

public class LeerCSV {
    public static void FiltroAdultos(String rutaOrigen, String rutaDestino){
        BufferedReader br= null;
        BufferedWriter bw= null;
        try {
            FileReader fr = new FileReader(rutaOrigen);
            FileWriter fw = new FileWriter(rutaDestino);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);


            String linea;
            linea = br.readLine();
            while ((linea= br.readLine()) != null){
                String[] datos = linea.split(",");

                int edad = Integer.parseInt(datos[1]);

                if (edad >= 18){
                    bw.write(linea);
                    bw.newLine();
                }
            }

        } catch (IOException e){
            System.err.println("Error de lectura/escritura: " + e.getMessage());
        } finally {
            try{
                if (br !=null) {
                    br.close();
                }
                if(bw != null) {
                    bw.close();
                }
            }catch (IOException e){
                    System.out.println("ERROR AL CERRAR FICHERO DE LECTURA");
            }
        }
    }
}
