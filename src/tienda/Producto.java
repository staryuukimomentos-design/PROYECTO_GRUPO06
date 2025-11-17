package tienda;
import javax.swing.JOptionPane;
/*@author Grupo 06 */
public class Producto {
    private String id;
    private String nombre;
    private double precio;
    private int stock;

    //constructor
    public Producto(String id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //Getter and Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double nuevoPrecio) {
        //Evitar el ingreso de precios negativos
        if (nuevoPrecio >= 0) {
            this.precio = nuevoPrecio;
            JOptionPane.showMessageDialog(null, "Precio registrado exitosamente", " Registro de precio", JOptionPane.PLAIN_MESSAGE);
            JOptionPane.showMessageDialog(null, String.format("Precio de de '%s' actualizado.\nNuevo precio: S/. %.2f ", this.nombre, this.precio),
                    "Modificacion exitosa", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "El precio no puede ser negativo.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int cantidad) {
        //Evitar el ingreso de cantidades negativas
        if (cantidad > 0) {
            this.stock += cantidad;
            JOptionPane.showMessageDialog(null, "Stock registrado exitosamente", " Registro de stock", JOptionPane.PLAIN_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "La cantidad a agregar debe ser positiva.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }

    //metodo para agregarStock
    public void agregarStock(int cantidad) {
        if (cantidad > 0) {
            this.stock += cantidad;
        } else {
            JOptionPane.showMessageDialog(null, "La cantidad a agregar debe ser positiva.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }

    //metodo para disminuirStock
    public boolean disminuirStock(int cantidad) {
        if (cantidad > 0 && this.stock >= cantidad) {
            this.stock -= cantidad;
            return true;
        } else if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "La cantidad a disminuir debe ser positiva.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        } else {
            JOptionPane.showMessageDialog(null, String.format("No hay suficiente stock para %s. \nStock actual: %d", this.nombre, this.stock), "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
    }
    
    
}
