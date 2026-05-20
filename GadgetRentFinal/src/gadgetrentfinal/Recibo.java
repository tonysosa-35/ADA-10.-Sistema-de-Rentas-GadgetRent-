/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

import java.util.ArrayList;
import java.util.List;

public class Recibo {
    private String idRecibo;
    private List<LineaDetalle> lineas;

    public Recibo(String idRecibo) {
        this.idRecibo = idRecibo;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(String descripcion, double subtotal) {
        this.lineas.add(new LineaDetalle(descripcion, subtotal));
    }

    // Composición: Clase interna privada. 
    // Solo existe si existe un Recibo.
    private class LineaDetalle {
        private String descripcion;
        private double subtotal;

        public LineaDetalle(String descripcion, double subtotal) {
            this.descripcion = descripcion;
            this.subtotal = subtotal;
        }
    }
}
