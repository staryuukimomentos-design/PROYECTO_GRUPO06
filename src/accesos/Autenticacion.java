package accesos;
import java.util.ArrayList;
import java.util.List;
import personas.Administrador;
import personas.Empleado;
import personas.Vendedor;
import DAO.EmpleadoDAO; // <-- 1. IMPORTA TU EMPLEADO DAO

/**
 *
 * @author Grupo 06
 */

public class Autenticacion {
     private List<Empleado> empleados;

    public Autenticacion() {

        EmpleadoDAO dao = new EmpleadoDAO(); 

        this.empleados = dao.obtenerTodos();
    }
    
    public Empleado validarCredenciales(String usuarioIngresado, String contraseñaIngresada) {
        for (Empleado emp : empleados) {
            if (emp.getUsuario().equals(usuarioIngresado) && emp.getContraseña().equals(contraseñaIngresada)) {
                return emp; //validado
            }
        }
        return null; // no validado
    }
    
    //Método para que Admin pueda agregar empleados
    public void agregarEmpleado(Empleado e) {
        empleados.add(e);
    }
    
    //Método obtener empleados
     public List<Empleado> getEmpleados() {
        return empleados;
    }

}
