/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nombre;
    private String documento;
    // Agregación: El cliente tiene una lista de artículos rentados
    private List<Articulo> articulosRentados;

    public Cliente(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
        this.articulosRentados = new ArrayList<>();
    }

    public void rentarArticulo(Articulo a) {
        articulosRentados.add(a);
    }

    public void darDeBaja() {
        // Si el cliente se da de baja, su lista se limpia, 
        // pero los artículos físicos siguen existiendo en el sistema.
        articulosRentados.clear();
    }
}
