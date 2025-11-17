package personas;
/*@author Grupo 06*/

//Clase Padre de Administrador y Vendedor
public abstract class Empleado {
    //declaración de variables
    protected String nombre;
    protected String usuario;
    protected String contraseña;
    protected String id;
    protected String tipoEmpleado; // "ADMIN" o "VENDEDOR"

    //Constructor
    public Empleado(String nombre, String usuario, String contraseña, String id, String tipoEmpleado) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.id = id;
        this.tipoEmpleado = tipoEmpleado;
    }
    
    // Método para mostrar información general del empleado
    public abstract String mostrarInfo();
    
    //Getters and setters
    public String getTipoEmpleado() {
        return tipoEmpleado;
    }

    public void setTipoEmpleado(String tipoEmpleado) {
        this.tipoEmpleado = tipoEmpleado;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    

}
