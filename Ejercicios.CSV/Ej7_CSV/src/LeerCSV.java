import java.io.*;

public class LeerCSV {
    public static void copiarDatos(String origen, String destino) {
        BufferedReader br = null;
        BufferedWriter bw = null;

        try {
            br = new BufferedReader(new FileReader(origen));
            bw = new BufferedWriter(new FileWriter(destino));

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Archivo copiado correctamente a: " + destino);
        } catch (IOException e) {
            System.err.println(e.getMessage());

        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
            if (bw != null) {
                try {
                    bw.close();
                } catch (IOException e) {
                    System.err.println(e.getMessage());
                }
            }
        }

    }
}