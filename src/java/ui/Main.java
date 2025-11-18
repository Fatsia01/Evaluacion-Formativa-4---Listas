package ui;

import data.GestorDatos;
import model.Productos;

import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        GestorDatos gestorDatos = new GestorDatos();//Instanciar la clase dentro de Main
        List<Productos> productos = gestorDatos.cargaProductos("centros.txt");

        System.out.println("=====LISTA SIN FILTRO=====");
        for (Productos producto: productos) { //Recorrido dentro de la ArrayList
            System.out.println(producto);
        }
        System.out.println("=====FIN LISTA SIN FILTRO=====");

        System.out.println("=====LISTA CON FILTRO=====");
        for (Productos productos1: productos) {
            if (productos1.getToneladas() >= 20000) {
                System.out.println(productos1);
            }
        }
        
        System.out.println("=====FIN LISTA SIN FILTRO=====");
    }
}
