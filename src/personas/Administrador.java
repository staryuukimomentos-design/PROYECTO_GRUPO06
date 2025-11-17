package personas;

/* @author Grupo 06*/
import java.util.ArrayList;
import javax.swing.JOptionPane;
import accesos.Autenticacion;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//Clase hijo 1 de Empleado
public class Administrador extends Empleado {

    //declaración de variables
    private static ArrayList<Vendedor> listaVendedores;

    public Administrador(String nombre, String usuario, String contraseña, String id, String tipoEmpleado) {
        super(nombre, usuario, contraseña, id, tipoEmpleado);
        this.listaVendedores = new ArrayList<>();
    }

    // Método para registrar un nuevo vendedor en Autenticacion con validación
    public void registrarVendedor(Autenticacion autenticacion, String nombre, String id, String usuario, String contraseña) {

        // 1. Patrones de validación usando Regex
        Pattern patronId = Pattern.compile("^V\\d{3}$"); // ID: V seguido de 3 dígitos (ej: V123)
        Pattern patronNombre = Pattern.compile("^[a-zA-ZñÑáéíóúÁÉÍÓÚ\\s]+$"); // Nombre: solo letras y espacios
        Pattern patronUsuario = Pattern.compile("^[a-zA-Z0-9]{4,12}$"); // Usuario: alfanumérico de 4 a 12 caracteres
        Pattern patronContraseña = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{8,}$"); // Contraseña: Mínimo 8 caracteres, 1 mayúscula, 1 minúscula, 1 número

        // 2. Validar cada campo con su patrón
        if (!patronNombre.matcher(nombre).matches()) {
            JOptionPane.showMessageDialog(null, "Error: El nombre solo puede contener letras y espacios.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return; // Detiene el método
        }

        if (!patronUsuario.matcher(usuario).matches()) {
            JOptionPane.showMessageDialog(null, "Error: El usuario debe tener entre 4 y 12 caracteres alfanuméricos.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return; // Detiene el método
        }

        if (!patronContraseña.matcher(contraseña).matches()) {
            JOptionPane.showMessageDialog(null, "Error: La contraseña debe tener al menos 8 caracteres, incluyendo una mayúscula, una minúscula y un número.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
            return; // Detiene el método
        }

        // Si todas las validaciones pasan, se procede con el registro
        Vendedor nuevov = new Vendedor(nombre, usuario, contraseña, id, "VENDEDOR", 0);

        // Se agrega a la lista local del Admin
        listaVendedores.add(nuevov);

        // Se agrega también a la lista central de empleados (Autenticacion)
        autenticacion.agregarEmpleado(nuevov);

        JOptionPane.showMessageDialog(
                null,
                String.format("Vendedor %s registrado con éxito.", nuevov.getNombre()),
                "Registro Exitoso",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Método para mostrar vendedores registrados
    public void mostrarVendedores() {
        if (listaVendedores.isEmpty()) {
            System.out.println("No hay vendedores registrados.");
        } else {
            for (Vendedor v : listaVendedores) {
                v.mostrarInfo();
            }
        }
    }

    @Override
    public String mostrarInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("\nID: ").append(id).append("\n");
        sb.append("\nNombre: ").append(nombre).append("\n");
        sb.append("\nUsuario: ").append(usuario).append("\n");
        return sb.toString();
    }
}
