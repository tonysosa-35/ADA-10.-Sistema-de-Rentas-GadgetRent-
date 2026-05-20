/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gadgetrentfinal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private List<Articulo> catalogo;
    private JTable tabla;

    public VentanaPrincipal() {
        catalogo = new ArrayList<>();
        cargarDatos(); // Llenamos la lista

        // Configuramos la ventana
        setTitle("GadgetRent - Inventario");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Configuramos el modelo de la tabla
        String[] columnas = {"Código", "Tipo", "Marca", "Costo Base"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        
        for (Articulo art : catalogo) {
            String tipo = "";
            if (art instanceof Laptop) tipo = "Laptop";
            else if (art instanceof Camara) tipo = "Cámara";
            else if (art instanceof Dron) tipo = "Dron";

            modelo.addRow(new Object[]{art.getCodigo(), tipo, art.getMarca(), "$" + art.getCostoBase()});
        }

        // Creamos la tabla visible
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Creamos el botón
        JButton btnDetalles = new JButton("Ver Detalles");
        btnDetalles.addActionListener(e -> verDetalles());
        
        JPanel panelAbajo = new JPanel();
        panelAbajo.add(btnDetalles);
        add(panelAbajo, BorderLayout.SOUTH); // Ponemos el botón abajo
    }

    private void cargarDatos() {
        // Artículos de prueba
        catalogo.add(new Laptop("LAP-001", "Dell", 500.0, 16));
        catalogo.add(new Camara("CAM-001", "Canon", 300.0, 24));
        catalogo.add(new Dron("DRN-001", "DJI", 800.0, 5000));
    }

    private void verDetalles() {
        int fila = tabla.getSelectedRow();
        if (fila >= 0) {
            String codigo = tabla.getValueAt(fila, 0).toString();
            Articulo seleccionado = null;
            
            // Buscamos el artículo en nuestra lista
            for (Articulo art : catalogo) {
                if (art.getCodigo().equals(codigo)) {
                    seleccionado = art;
                    break;
                }
            }
            
            // Si lo encuentra, abre la ventana de detalles
            if (seleccionado != null) {
                VentanaDetalles vd = new VentanaDetalles(seleccionado);
                vd.setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona un artículo de la tabla primero.");
        }
    }
}
