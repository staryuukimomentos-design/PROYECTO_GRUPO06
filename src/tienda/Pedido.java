package tienda;

import java.util.List;

public class Pedido {
    private int idPedido;
    private double total;
    private List<DetallePedido> detalles;

    public Pedido() {
    }

    public Pedido(int idPedido, double total, List<DetallePedido> detalles) {
        this.idPedido = idPedido;
        this.total = total;
        this.detalles = detalles;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }
}
