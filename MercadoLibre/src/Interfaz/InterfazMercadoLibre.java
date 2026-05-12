package Interfaz;

import java.awt.BorderLayout;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import Mundo.Producto;
import Mundo.StockInsuficienteException;
import Mundo.Carrito;
import Mundo.IdRepetidoException;

public class InterfazMercadoLibre extends JFrame {

    private PanelBotones panelBotones;
    private PanelResultados panelResultados;
    private PanelRegistro panelRegistro;
    private PanelCarrito panelCarrito;
    private Carrito carrito;

    private ArrayList<Producto> productos;

    public InterfazMercadoLibre() {
        productos = new ArrayList<>();

        setTitle("Mercado Libre");
        setSize(900, 600);
        setResizable(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        panelRegistro = new PanelRegistro();
        panelBotones = new PanelBotones(this);
        panelResultados = new PanelResultados();
        carrito = new Carrito();
        panelCarrito = new PanelCarrito();
        
        
        add(panelCarrito, BorderLayout.EAST);
        add(panelRegistro, BorderLayout.NORTH);
        add(panelResultados, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    public void registrarProducto() {
        try {
            int id = panelRegistro.getCodigo();
            String nombre = panelRegistro.getNombreProducto();
            String descripcion = panelRegistro.getDescripcion();
            String categoria = panelRegistro.getCategoria();
            double precio = panelRegistro.getPrecio();
            int stock = panelRegistro.getStock();

            Producto producto = new Producto(id, nombre, descripcion, categoria, precio, stock);
            productos.add(producto);

            JOptionPane.showMessageDialog(this, "Producto registrado correctamente");

            panelRegistro.limpiarCampos();
            consultarProductos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: revisa que los datos estén bien escritos");
        }
    }
    
    public void agregarAlCarrito() {

        try {

            int codigo = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese código del producto")
            );

            int cantidad = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese cantidad")
            );

            for (Producto p : productos) {

                if (p.getId() == codigo) {

                	int cantidadEnCarrito = carrito.obtenerCantidadProducto(p.getId());

                	if (cantidad + cantidadEnCarrito > p.getStock()) {

                	    JOptionPane.showMessageDialog(this,
                	            "No puedes agregar esa cantidad. Stock disponible: "
                	            + p.getStock()
                	            + "\nYa tienes en carrito: "
                	            + cantidadEnCarrito);

                	    return;
                	}

                    carrito.agregarProducto(p, cantidad);

                    panelCarrito.actualizarCarrito(carrito);

                    JOptionPane.showMessageDialog(this,
                            "Producto agregado al carrito");

                    return;
                }
            }

            JOptionPane.showMessageDialog(this,
                    "Producto no encontrado");

        }
        catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error en los datos");
        }
    }

    public void consultarProductos() {
        panelResultados.mostrarProductos(productos);
    }
    
    public void confirmarCompra() {

        if (carrito.getProductos().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío");
            return;
        }

        try {
            for (int i = 0; i < carrito.getProductos().size(); i++) {

                Producto p = carrito.getProductos().get(i);
                int cantidad = carrito.getCantidades().get(i);

                p.vender(cantidad);
            }

            carrito.vaciarCarrito();

            panelCarrito.actualizarCarrito(carrito);
            consultarProductos();

            JOptionPane.showMessageDialog(this, "Compra realizada correctamente");

        } catch (StockInsuficienteException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    public void validarIdProducto(int id) throws IdRepetidoException {

        for (Producto p : productos) {

            if (p.getId() == id) {

                throw new IdRepetidoException(
                        "Ya existe un producto con ID: " + id
                );
            }
        }
    }

    public static void main(String[] args) {
        InterfazMercadoLibre ventana = new InterfazMercadoLibre();
        ventana.setVisible(true);
    }
}