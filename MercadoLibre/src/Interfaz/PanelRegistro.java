package Interfaz;

import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.TitledBorder;

public class PanelRegistro extends JPanel {

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtDescripcion;
    private JComboBox<String> cbCategoria;
    private JTextField txtPrecio;
    private JSpinner spStock;

    public PanelRegistro() {
        TitledBorder borde = BorderFactory.createTitledBorder("Registro de Producto");
        setBorder(borde);
        borde.setTitleColor(Color.GREEN);

        setLayout(new GridLayout(6, 2, 5, 5));

        add(new JLabel("Código del producto:"));
        txtCodigo = new JTextField();
        add(txtCodigo);

        add(new JLabel("Nombre del producto:"));
        txtNombre = new JTextField();
        add(txtNombre);

        add(new JLabel("Descripción:"));
        txtDescripcion = new JTextField();
        add(txtDescripcion);

        add(new JLabel("Categoría:"));

        cbCategoria = new JComboBox<>(new String[]{
            "Tecnología",
            "Hogar",
            "Ropa",
            "Vehículos",
            "Deportes",
            "Belleza",
            "Juguetes",
            "Herramientas",
            "Otros"
        });

        add(cbCategoria);

        add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        add(txtPrecio);

        add(new JLabel("Stock:"));

        spStock = new JSpinner(
            new SpinnerNumberModel(
                1,      // valor inicial
                0,      // mínimo
                9999,   // máximo
                1       // incremento
            )
        );

        add(spStock);
    }

    public int getCodigo() {
        return Integer.parseInt(txtCodigo.getText());
    }

    public String getNombreProducto() {
        return txtNombre.getText();
    }

    public String getDescripcion() {
        return txtDescripcion.getText();
    }

    public String getCategoria() {
        return cbCategoria.getSelectedItem().toString();
    }

    public double getPrecio() {
        return Double.parseDouble(txtPrecio.getText());
    }

    public int getStock() {
        return (int) spStock.getValue();
    }

    public void limpiarCampos() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        cbCategoria.setSelectedIndex(0);
        txtPrecio.setText("");
        spStock.setValue(1);
    }
}