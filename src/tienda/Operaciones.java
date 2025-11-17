package tienda;

import javax.swing.JOptionPane;

/**
 * @author Grupo 06*/

public class Operaciones {
    private String id;
    private String nombre;
    private double precio;
    private int stock;

    //Inventario único
    private static final Inventario miInventario = new Inventario();

    //Operaciones objeto universal
    private static final Operaciones ope = new Operaciones();
    
    public static void registro(String id, String nombre, double precio, int stock) {
        Producto nuevoProducto = new Producto(id, nombre, precio, stock);
        miInventario.agregarProducto(nuevoProducto);
    }
    
    //Sobrecarga:
        //método estático para llamar desde otras clases
        public static void llamaInv(){
            ope.MostrarInventario();
        }
        
        //Traer métodos desde el Inventario
        public void MostrarInventario(){
            miInventario.mostrarInventario();
        }
        
      
    
}
