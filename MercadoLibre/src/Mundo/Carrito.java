package Mundo;

import java.util.ArrayList;

public class Carrito {

    private ArrayList<Producto> productos;
    private ArrayList<Integer> cantidades;

    public Carrito() {
        productos = new ArrayList<>();
        cantidades = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == producto.getId()) {

                int cantidadActual = cantidades.get(i);
                cantidades.set(i, cantidadActual + cantidad);
                return;
            }
        }

        productos.add(producto);
        cantidades.add(cantidad);
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public ArrayList<Integer> getCantidades() {
        return cantidades;
    }

    public double calcularTotal() {

        double total = 0;

        for (int i = 0; i < productos.size(); i++) {
            total += productos.get(i).getPrecio() * cantidades.get(i);
        }

        return total;
    }
    
    public int obtenerCantidadProducto(int idProducto) {

        for (int i = 0; i < productos.size(); i++) {

            if (productos.get(i).getId() == idProducto) {
                return cantidades.get(i);
            }
        }

        return 0;
    }

    public void vaciarCarrito() {
        productos.clear();
        cantidades.clear();
    }
}
