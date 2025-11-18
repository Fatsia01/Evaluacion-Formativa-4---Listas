package data;

import model.Productos;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorDatos {

    public List<Productos> cargaProductos (String resourceName) throws IOException {

        List<Productos> productosList = new ArrayList<>(); //Inicializar la lista

        ClassLoader classLoader =getClass().getClassLoader();

        try {
            InputStream archivo = classLoader.getResourceAsStream(resourceName);
            if (archivo == null) {
                System.err.println("No se encuentra el centro " + resourceName);
                return productosList;
            }

            try {
                BufferedReader br = new BufferedReader(new InputStreamReader(archivo));

                String linea; //Variable donde se va a almacenar la linea
                int nroLinea = 0; //Numero de linea que se va a revisar

                while ((linea = br.readLine()) != null) {
                    nroLinea++; //Para sumar la linea

                    if (linea.trim().isEmpty()) continue;

                    //Separamos el archivo por ;
                    String[] split = linea.split(";");

                    if (split.length != 3) {
                        System.err.println("Linea " + nroLinea + " invalida");
                        continue;
                    }

                    String nombre = split[0].trim();
                    String comuna = split[1].trim();
                    String toneladasStr = split[2].trim();

                    double toneladas = Double.parseDouble(toneladasStr); //Para transformar de String a Double las toneladas


                    Productos productos = new Productos(nombre,comuna,toneladas);
                    productosList.add(productos);

                }
            } catch (NullPointerException exception) {
                System.err.println("D");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return productosList;
    }
}
