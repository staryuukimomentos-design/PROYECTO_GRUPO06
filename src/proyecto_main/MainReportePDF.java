package proyecto_main;

import DAO.EmpleadoDAO;
import DAO.ProductoDAO;
import java.nio.file.Paths;
import java.util.List;
import personas.Empleado;
import tienda.Producto;

public class MainReportePDF {

    public static void main(String[] args) throws Exception {
        ProductoDAO pdao = new ProductoDAO();
        EmpleadoDAO edao = new EmpleadoDAO();

        List<Producto> productos = pdao.obtenerTodos();
        List<Empleado> empleados = edao.obtenerTodos();

//        new ReportePDFService().generarConsolidado(
//                productos,
//                empleados,
//                Paths.get("reporte_productos_empleados.pdf")
//        );

//        new ReportePDFService().generarSoloProductos(productos, Paths.get("reporte_productos.pdf"));
//
//        new ReportePDFService().generarSoloEmpleados(empleados, Paths.get("reporte_empleados.pdf"));
//
//        System.out.println("Reporte generado: reporte_productos_empleados.pdf");
    }
}
