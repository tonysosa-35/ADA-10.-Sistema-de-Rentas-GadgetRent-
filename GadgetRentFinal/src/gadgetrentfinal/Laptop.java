/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

public class Laptop extends Articulo implements Rastreable {
    private int ram;

    public Laptop(String codigo, String marca, double costoBase, int ram) {
        super(codigo, marca, costoBase);
        this.ram = ram;
    }

    @Override
    public double calcularSeguro() {
        return ram * 5.0; 
    }

    @Override
    public void conectarRastreo() {
        System.out.println("Laptop " + codigo + " conectada a la red GPS.");
    }
    
    public int getRam() { return ram; }
}
