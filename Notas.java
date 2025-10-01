import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Notas {
    public static void main(String[] args) {
        // Nombre del archivo de texto
        String nombreArchivo = "mis_notas.txt";

        // Escritura en el archivo
        try {
            // FileWriter permite escribir en el archivo
            FileWriter fw = new FileWriter(nombreArchivo);
            // PrintWriter facilita la escritura de texto
            PrintWriter pw = new PrintWriter(fw);

            // Escribimos tres notas (puedes cambiarlas)
            pw.println("Hoy aprendí a manejar archivos en Java.");
            pw.println("Practiqué el uso de FileWriter y PrintWriter.");
            pw.println("También repasé la importancia de cerrar archivos.");

            // Cerramos el escritor
            pw.close();
            System.out.println("✅ Archivo escrito correctamente.\n");

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        // Lectura del archivo
        try {
            // FileReader permite abrir el archivo
            FileReader fr = new FileReader(nombreArchivo);
            // BufferedReader permite leer línea por línea
            BufferedReader br = new BufferedReader(fr);

            String linea;
            System.out.println("📖 Contenido del archivo:");
            // Leemos cada línea hasta que no haya más
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            // Cerramos el lector
            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
