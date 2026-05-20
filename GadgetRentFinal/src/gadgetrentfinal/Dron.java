/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

public class Dron extends Articulo implements Rastreable {
    private int rangoVuelo;

    public Dron(String codigo, String marca, double costoBase, int rangoVuelo) {
        super(codigo, marca, costoBase);
        this.rangoVuelo = rangoVuelo;
    }

    @Override
    public double calcularSeguro() {
        return rangoVuelo * 0.5; 
    }

    @Override
    public void conectarRastreo() {
        System.out.println("Dron " + codigo + " rastreado en tiempo real.");
    }
    
    public int getRangoVuelo() { return rangoVuelo; }
}
