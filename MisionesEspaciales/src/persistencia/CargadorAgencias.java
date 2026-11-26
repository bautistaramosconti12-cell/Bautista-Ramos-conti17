package persistencia;
import entidades.Agencia;
import java.io.*;
import java.util.*;

public class CargadorAgencias {
    public static List<Agencia> cargar() throws IOException {
        List<Agencia> agencias = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("agencias.csv"))) {
            br.readLine();
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(",", -1);
                if (datos.length != 5) throw new IOException("Fila CSV incorrecta");
                agencias.add(new Agencia(Integer.parseInt(datos[0].trim()), datos[1], datos[2], Integer.parseInt(datos[3].trim()), datos[4]));
            }
        }
        return agencias;
    }
}
