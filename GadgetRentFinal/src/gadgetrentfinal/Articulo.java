/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

public abstract class Articulo {
    protected String codigo;
    protected String marca;
    protected double costoBase;

    public Articulo(String codigo, String marca, double costoBase) {
        this.codigo = codigo;
        this.marca = marca;
        this.costoBase = costoBase;
    }

    public abstract double calcularSeguro();

    public String getCodigo() { return codigo; }
    public String getMarca() { return marca; }
    public double getCostoBase() { return costoBase; }
}
