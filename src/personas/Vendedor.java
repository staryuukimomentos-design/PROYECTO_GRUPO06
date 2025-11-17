package personas;

/**
 *
 * @author Grupo 06
 */
//Clase hijo de Empleado
public class Vendedor extends Empleado {

    private int ventasRealizadas;

    public Vendedor(String nombre, String usuario, String contraseña, String id, String tipoEmpleado, int ventas) {
        super(nombre, usuario, contraseña, id, tipoEmpleado = "VENDEDOR");
        this.ventasRealizadas = 0;
    }

    public void registrarVenta() {
        ventasRealizadas++;
    }

    @Override
    public String mostrarInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nID: ").append(id).append("\n");
        sb.append("\nNombre: ").append(nombre).append("\n");
        sb.append("\nUsuario: ").append(usuario).append("\n");
        return sb.toString();

    }
    
    public String mostrarInfo(int ventaRealizada) {
        StringBuilder sb = new StringBuilder();
        sb.append("\nID: ").append(id).append("\n");
        sb.append("\nNombre: ").append(nombre).append("\n");
        sb.append("\nUsuario: ").append(usuario).append("\n");
        sb.append("\nVentas Realizadas: ").append(ventasRealizadas).append("\n");
        return sb.toString();

    }
}
