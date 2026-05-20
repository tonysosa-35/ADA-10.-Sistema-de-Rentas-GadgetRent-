/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

import java.io.*;
import java.util.List;

public class GestorCSV {
    // Guarda los datos simulando un respaldo
    public static void guardarInventario(List<Articulo> catalogo) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("inventario.csv"))) {
            for (Articulo a : catalogo) {
                if (a instanceof Laptop) {
                    writer.println("Laptop," + a.getCodigo() + "," + a.getMarca() + "," + a.getCostoBase() + "," + ((Laptop)a).getRam());
                } else if (a instanceof Camara) {
                    writer.println("Camara," + a.getCodigo() + "," + a.getMarca() + "," + a.getCostoBase() + "," + ((Camara)a).getMegapixeles());
                } else if (a instanceof Dron) {
                    writer.println("Dron," + a.getCodigo() + "," + a.getMarca() + "," + a.getCostoBase() + "," + ((Dron)a).getRangoVuelo());
                }
            }
            System.out.println("Respaldo CSV guardado con éxito.");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}
