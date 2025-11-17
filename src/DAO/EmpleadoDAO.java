package DAO;

import Conexion.Conectar;
import interfaz_dao.interface_empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import personas.Empleado;
import personas.Vendedor;

public class EmpleadoDAO extends Conectar implements interface_empleado{

    public boolean crear(Empleado e) {
        conectar();
        String sql = "INSERT INTO empleado (id, nombre, usuario, `contraseña`, tipoEmpleado) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = getConexion().prepareStatement(sql);
            ps.setString(1, e.getId());
            ps.setString(2, e.getNombre());
            ps.setString(3, e.getUsuario());
            ps.setString(4, e.getContraseña());
            ps.setString(5, e.getTipoEmpleado());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public List<Empleado> obtenerTodos() {
        conectar();
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, usuario, `contraseña`, tipoEmpleado FROM empleado";
        try {
            Statement st = getConexion().createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                Empleado e = new Empleado(
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("contraseña"),
                        rs.getString("id"),
                        rs.getString("tipoEmpleado")
                ) {
                    @Override
                    public String mostrarInfo() {
                        return "";
                    }
                };
                lista.add(e);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            desconectar();
        }
        return lista;
    }

    public boolean actualizar(Empleado e) {
        conectar();
        String sql = "UPDATE empleado SET nombre = ?, usuario = ?, `contraseña` = ?, tipoEmpleado = ? WHERE id = ?";
        try {
            PreparedStatement ps = getConexion().prepareStatement(sql);
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getUsuario());
            ps.setString(3, e.getContraseña());
            ps.setString(4, e.getTipoEmpleado());
            ps.setString(5, e.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public boolean borrar(String id) {
        conectar();
        String sql = "DELETE FROM empleado WHERE id = ?";
        try {
            PreparedStatement ps = getConexion().prepareStatement(sql);
            ps.setString(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        } finally {
            desconectar();
        }
    }

    public Empleado obtenerPorId(String id) {
        conectar();
        Empleado e = null;
        String sql = "SELECT id, nombre, usuario, `contraseña`, tipoEmpleado FROM empleado WHERE id = ?";
        try {
            PreparedStatement ps = getConexion().prepareStatement(sql);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                e = new Empleado(
                        rs.getString("nombre"),
                        rs.getString("usuario"),
                        rs.getString("contraseña"),
                        rs.getString("id"),
                        rs.getString("tipoEmpleado")
                ) {
                    @Override
                    public String mostrarInfo() {
                        return "";
                    }
                };
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            desconectar();
        }
        return e;
    }
}
