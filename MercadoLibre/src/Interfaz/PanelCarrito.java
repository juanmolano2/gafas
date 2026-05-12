package Interfaz;

import Mundo.Carrito;
import Mundo.Producto;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class PanelCarrito extends JPanel {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblTotal;

    public PanelCarrito() {

        TitledBorder borde = BorderFactory.createTitledBorder("Carrito");
        setBorder(borde);
        borde.setTitleColor(Color.BLUE);

        setLayout(new BorderLayout());

        modelo = new DefaultTableModel();

        modelo.addColumn("Producto");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Precio");
        modelo.addColumn("Subtotal");

        tabla = new JTable(modelo);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        lblTotal = new JLabel("TOTAL: $0");

        add(lblTotal, BorderLayout.SOUTH);
    }

    public void actualizarCarrito(Carrito carrito) {

        modelo.setRowCount(0);

        for (int i = 0; i < carrito.getProductos().size(); i++) {

            Producto p = carrito.getProductos().get(i);
            int cantidad = carrito.getCantidades().get(i);

            double subtotal = p.getPrecio() * cantidad;

            Object[] fila = {
                p.getNombre(),
                cantidad,
                p.getPrecio(),
                subtotal
            };

            modelo.addRow(fila);
        }

        lblTotal.setText("TOTAL: $" + carrito.calcularTotal());
    }
}