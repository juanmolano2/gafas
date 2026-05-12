package Interfaz;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class PanelBotones extends JPanel {

    private JButton btnRegistrar;
    private JButton btnConsultar;
    private JButton btnCarrito;
    private JButton btnConfirmarCompra;

    private InterfazMercadoLibre interfazMercadoLibre;

    public PanelBotones(InterfazMercadoLibre interfazMercadoLibre) {
        this.interfazMercadoLibre = interfazMercadoLibre;

        TitledBorder borde = BorderFactory.createTitledBorder("Opciones");
        setBorder(borde);
        borde.setTitleColor(Color.GREEN);

        setLayout(new GridLayout(1, 2, 5, 5));

        //crea un nuevo boton
        btnRegistrar = new JButton("REGISTRAR");
        btnConsultar = new JButton("CONSULTAR");
        btnCarrito = new JButton("AGREGAR CARRITO");
        btnConfirmarCompra = new JButton("CONFIRMAR COMPRA");
        
        //asigna las acciones a cada boton
        btnRegistrar.addActionListener(e -> this.interfazMercadoLibre.registrarProducto());
        btnConsultar.addActionListener(e -> this.interfazMercadoLibre.consultarProductos());
        btnCarrito.addActionListener(e -> this.interfazMercadoLibre.agregarAlCarrito());
        btnConfirmarCompra.addActionListener(e -> this.interfazMercadoLibre.confirmarCompra());

        //añade el boton al panel
        add(btnRegistrar);
        add(btnConsultar);
        add(btnCarrito);
        add(btnConfirmarCompra);
    }
}
