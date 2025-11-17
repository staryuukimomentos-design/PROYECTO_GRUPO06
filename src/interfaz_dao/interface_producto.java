/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaz_dao;

import java.util.List;
import tienda.Producto;

/**
 *
 * @author USUARIO
 */
public interface interface_producto {
    public boolean crear(Producto p);
    public List<Producto> obtenerTodos();
    public boolean actualizar(Producto p);
    public boolean borrar(String id);
    public Producto obtenerPorId(String id);
}
