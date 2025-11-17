//Clase de accesos a menu de admin o vendedor
package accesos;
import vista.Vendedor_Menu;
import personas.Empleado;
import personas.Vendedor;
import vista.Admin_Menu;
import vista.Vendedor_Menu;
/* @author Grupo 06*/

public class AccesoMenu {
    private int menu;
    private Empleado empleadoLogueado;

    //constuctor
    public AccesoMenu() {
        this.menu = 0;
        this.empleadoLogueado = null;
    }

    //Getter and Setter de AccesoMenu
        public int getMenu(){
            return menu;
        }

        public void setMenu(int num, Empleado empleado){
            this.menu = num;
            this.empleadoLogueado = empleado;
        }
        
        /*Metodo para acceder a las ventanas de menus | segun cargo*/
        public void AccederMenu(){
            switch (getMenu()) {
                //si es admin
                case 1:
                    Admin_Menu adminMenu = new Admin_Menu();
                    adminMenu.AbrirMenuAdmin();
                break;
                //si es vendedor
                case 2:
                    // Abre el menú del vendedor
                    Vendedor_Menu vendedorMenu = new Vendedor_Menu();
                    vendedorMenu.setVisible(true);
                break;
            default:
                //denegado_no abre nada
                break;
        }

        
        }        
}
