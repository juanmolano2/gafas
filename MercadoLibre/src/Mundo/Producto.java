package Mundo;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private String categoria;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, String descripcion, String categoria, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
        }
    }
    
    public void vender(int cantidad) throws StockInsuficienteException {

        if(cantidad > stock) {

            throw new StockInsuficienteException(
                "No hay suficiente stock de " + nombre
            );
        }

        stock -= cantidad;
    }
}
