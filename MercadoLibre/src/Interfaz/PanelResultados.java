package Interfaz;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import Mundo.Producto;

public class PanelResultados extends JPanel {

    private JTable tabla;
    private DefaultTableModel modelo;

    public PanelResultados() {
        TitledBorder borde = BorderFactory.createTitledBorder("Resultados");
        setBorder(borde);
        borde.setTitleColor(Color.GREEN);

        setLayout(new BorderLayout());

        modelo = new DefaultTableModel();
        modelo.addColumn("Código");
        modelo.addColumn("Nombre");
        modelo.addColumn("Descripción");
        modelo.addColumn("Categoría");
        modelo.addColumn("Precio");
        modelo.addColumn("Stock");

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public void mostrarProductos(ArrayList<Producto> productos) {
        modelo.setRowCount(0);

        for (Producto p : productos) {
            Object[] fila = {
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getCategoria(),
                p.getPrecio(),
                p.getStock()
            };

            modelo.addRow(fila);
        }
    }
}