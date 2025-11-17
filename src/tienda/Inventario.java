
package tienda;
import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

/**
 *
 * @author Grupo 06
 */

public class Inventario {
    
    // AGREGACIÓN: El inventario TIENE productos, pero no los crea ni destruye
     private ArrayList<Producto> productos;

    // Constructor
    public Inventario() {
        this.productos = new ArrayList<>();
        inicializarProductosPrueba(); // Productos iniciales
    }
    
    // Inicializar productos de prueba
    private void inicializarProductosPrueba() {
        // Algunos productos iniciales para que no esté vacío
        productos.add(new Producto("P001", "Coca Cola 500ml", 3.50, 40));
        productos.add(new Producto("P002", "Pan Integral", 2.80, 25));
        productos.add(new Producto("P003", "Leche Gloria 1L", 4.20, 30));
    }
    
    // Método para agregar un producto al inventario
    public void agregarProducto(Producto nuevoproducto) {
        
        for (Producto p : productos) {
            if (p.getId().equals(nuevoproducto.getId())) {
                JOptionPane.showMessageDialog(null, "Error: Ya existe un producto con este ID.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }
        
        Pattern patronID = Pattern.compile("^P\\d{3}$");      
        Matcher maID = patronID.matcher(nuevoproducto.getId());
        
        //evitar registro de productos con datos inválidos
        if (!maID.matches()) {
            JOptionPane.showMessageDialog(null, "Error en el ID (Debe ser P seguido de 3 digitos)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } 
   
        if (!nuevoproducto.getNombre().matches("^[a-zA-ZñÑáéíóúÁÉÍÓÚ\\s]+$")){
            JOptionPane.showMessageDialog(null, "Error en el nombre. Solo se permiten letras y espacios, y el campo no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (nuevoproducto.getPrecio() <= 0 || nuevoproducto.getStock() <= 0) {
            JOptionPane.showMessageDialog(null,"Ha ingresado un valor incorrecto (precio/stock) por favor ingrese un valor positivo", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        productos.add(nuevoproducto);
        JOptionPane.showMessageDialog(null, String.format("Producto '%s' agregado al inventario", nuevoproducto.getNombre()), "Registro Exitoso", JOptionPane.INFORMATION_MESSAGE);

        
    }

    // Método para buscar producto por ID
    public Producto buscarProductoPorId(String id) {
        for (Producto producto : productos) {
            if (producto.getId().equals(id)) {
                return producto;
            }
        }
        return null; // No encontrado
    }
    
    // Método para buscar producto por nombre
    public Producto buscarProductoPorNombre(String nombre) {
        for (Producto producto : productos) {
            if (producto.getNombre().contains(nombre)) {
                return producto;
            }
        }
        return null; // No encontrado
    }
    
    
    // Obtener todos los productos
    public ArrayList<Producto> getTodosLosProductos() {
        return new ArrayList<>(productos);
    }
    
    // Obtener cantidad total de productos en inventario
    public int getCantidadProductos() {
        return productos.size();
    }
    
     // Verificar si el inventario está vacío
    public boolean estaVacio() {
        return productos.isEmpty();
    }
    
     // Método para obtener solo los IDs de los productos
    public List<String> obtenerTodosLosIdsProductos() {
        List<String> ids = new ArrayList<>();
        for (Producto p : productos) {
            ids.add(p.getId());
        }
        return ids;
    }
    
    // Método para eliminar producto del inventario
    public boolean eliminarProducto(String id) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            productos.remove(producto);
            return true;
        }
        return false; 
    }
    
    
public void mostrarInventario(){
        //caso de inventario vacío
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "El inventario está vacío");
            return;
        }
        // Direccion de ubicacion general
        String rutaBaseProyecto = System.getProperty("user.dir");
        String nombreCarpeta = "Archivos";
        //user.dir (varía)/src/Archivos/
        File directorioArchivos = new File(rutaBaseProyecto + File.separator + "src" + File.separator + nombreCarpeta);
        String archivoHTML = "inventario_productos.html";
        String archivoCSS = "InventarioEstilo.css";
        File carpeta = new File(nombreCarpeta);
        //user.dir (varía)/src/Archivos/inventario_productos.html -> direccion donde se genera el html
        File html = new File(directorioArchivos, archivoHTML);
        
        try (PrintWriter pw = new PrintWriter(html, "UTF-8")) { // Se añade UTF-8
            
            
            pw.println("<!DOCTYPE html>");
            pw.println("<html lang=\"es\">");
            pw.println("<head>");
            pw.println("  <meta charset=\"UTF-8\">");
            pw.println("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            pw.println("  <title>Reporte de Inventario - Moyi Market</title>");
            pw.println("  <link rel=\"stylesheet\" href=\"" + archivoCSS + "\">");
            pw.println("</head>");
            pw.println("<body>");
            
            pw.println("  <div class=\"container\">");
            pw.println("    <div class=\"header\">");
            pw.println("      <h1>Reporte de Inventario</h1>");
            pw.println("      <p>Moyi Market - Inventario Actual</p>");
            pw.println("    </div>");
            
            pw.println("    <table>");
            pw.println("      <thead>");
            pw.println("        <tr>");
            pw.println("          <th class=\"t_id\">ID</th>");
            pw.println("          <th class=\"t_nombre\">Nombre</th>");
            pw.println("          <th class=\"t_precio\">Precio</th>");
            pw.println("          <th class=\"t_stock\">Stock</th>");
            pw.println("        </tr>");
            pw.println("      </thead>");
            pw.println("      <tbody>");

            for (int i = 0; i < productos.size(); i++) {
                Producto p = productos.get(i);
                pw.println("        <tr>");
                pw.println("          <td class=\"id\">" + p.getId() + "</td>");
                pw.println("          <td class=\"nombre\">" + p.getNombre() + "</td>");
                pw.printf("          <td class=\"precio\">S/. %.2f</td>\n", p.getPrecio());
                pw.println("          <td class=\"stock\">" + p.getStock() + "</td>");
                pw.println("        </tr>");
            }

            pw.println("      </tbody>");
            pw.println("    </table>");
            pw.println("  </div>"); // Cierre de .container
            pw.println("</body>");
            pw.println("</html>");

            pw.flush();

            int popup = JOptionPane.showConfirmDialog(null,
                    "Inventario generado en el archivo: " + html.getAbsolutePath() + "\n¿Deseas abrirlo en tu navegador?",
                    "Inventario HTML Generado",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (popup == JOptionPane.YES_OPTION) {
                //verificar que se pueda abrir el inventario desde tu navegador predeterminado
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().browse(html.toURI());
                } else {
                    JOptionPane.showMessageDialog(null,
                            "Tu sistema no soporta la apertura automática de archivos web.",
                            "Error al Abrir", JOptionPane.ERROR_MESSAGE);
                }
            }
        //error en la generacion o apertura del archivo
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al generar o abrir el archivo HTML:\n" + e.getMessage(),
                    "Error de Archivo", JOptionPane.ERROR_MESSAGE);
        }
    }
}