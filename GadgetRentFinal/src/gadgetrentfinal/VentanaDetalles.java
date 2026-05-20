/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

import javax.swing.*;
import java.awt.*;

public class VentanaDetalles extends JFrame {
    
    public VentanaDetalles(Articulo art) {
        setTitle("Detalles del Equipo");
        setSize(300, 250);
        setLocationRelativeTo(null); // Centra la ventana
        setLayout(new GridLayout(5, 2, 10, 10)); // Cuadrícula para las cajas de texto

        // Agregamos las etiquetas y cajas de texto
        add(new JLabel(" Código:"));
        add(new JTextField(art.getCodigo()));

        add(new JLabel(" Marca:"));
        add(new JTextField(art.getMarca()));

        add(new JLabel(" Costo Base Diario:"));
        add(new JTextField("$" + art.getCostoBase()));

        add(new JLabel(" Tarifa de Seguro:"));
        add(new JTextField("$" + art.calcularSeguro()));

        // Muestra el dato extra dependiendo de qué equipo sea
        add(new JLabel(" Característica:"));
        if (art instanceof Laptop) {
            add(new JTextField(((Laptop) art).getRam() + " GB RAM"));
        } else if (art instanceof Camara) {
            add(new JTextField(((Camara) art).getMegapixeles() + " Megapíxeles"));
        } else if (art instanceof Dron) {
            add(new JTextField(((Dron) art).getRangoVuelo() + " metros de rango"));
        }
    }
}
