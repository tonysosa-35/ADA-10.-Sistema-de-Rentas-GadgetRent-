/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

public class Camara extends Articulo {
    private int megapixeles;

    public Camara(String codigo, String marca, double costoBase, int megapixeles) {
        super(codigo, marca, costoBase);
        this.megapixeles = megapixeles;
    }

    @Override
    public double calcularSeguro() {
        return 150.0; 
    }
    
    public int getMegapixeles() { return megapixeles; }
}
