package DAO;

import Conexion.Conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import tienda.DetallePedido;
import tienda.Pedido;
import tienda.Producto;

public class PedidoDAO extends Conectar {

    public int registrar(Pedido pedido) {
        conectar();
        Connection cn = getConexion();
        int idPedido = 0;
        try {
            cn.setAutoCommit(false);

            String sqlPed = "INSERT INTO pedido (fecha, total) VALUES (NOW(), ?)";
            PreparedStatement psPed = cn.prepareStatement(sqlPed, Statement.RETURN_GENERATED_KEYS);
            psPed.setDouble(1, pedido.getTotal());
            psPed.executeUpdate();

            ResultSet rs = psPed.getGeneratedKeys();
            if (rs.next()) {
                idPedido = rs.getInt(1);
            }

            String sqlDet = "INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES (?,?,?,?,?)";
            PreparedStatement psDet = cn.prepareStatement(sqlDet);

            String sqlUpd = "UPDATE producto SET stock = stock - ? WHERE id = ?";
            PreparedStatement psUpd = cn.prepareStatement(sqlUpd);

            List<DetallePedido> dets = pedido.getDetalles();
            for (DetallePedido d : dets) {
                Producto p = d.getProducto();

                psDet.setInt(1, idPedido);
                psDet.setString(2, p.getId());
                psDet.setInt(3, d.getCantidad());
                psDet.setDouble(4, d.getPrecioUnitario());
                psDet.setDouble(5, d.getSubtotal());
                psDet.addBatch();

                psUpd.setInt(1, d.getCantidad());
                psUpd.setString(2, p.getId());
                psUpd.addBatch();
            }

            psDet.executeBatch();
            psUpd.executeBatch();

            cn.commit();
        } catch (SQLException ex) {
            ex.printStackTrace();
            try {
                cn.rollback();
            } catch (SQLException e2) {
                e2.printStackTrace();
            }
            idPedido = 0;
        } finally {
            try {
                cn.setAutoCommit(true);
            } catch (SQLException e3) {
                e3.printStackTrace();
            }
            desconectar();
        }
        return idPedido;
    }
}
