import java.io.*;

public class LeerCSV {
    public static void leer (String ruta){
        BufferedReader br = null;
        try{
            FileReader fw = new FileReader(ruta);
            br = new BufferedReader(fw);

            String linea;
            while((linea = br.readLine()) != null){
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
        finally {
            if (br == null){
                try{
                    br.close();
                } catch (IOException e) {
                    System.err.println("Error al cerrar el fichero de lectura");
                }
            }
        }
        }
}
