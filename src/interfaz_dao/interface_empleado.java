/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaz_dao;

import java.util.List;
import personas.Empleado;

/**
 *
 * @author USUARIO
 */
public interface interface_empleado {
    public List<Empleado> obtenerTodos();
    public boolean crear(Empleado e);
    public boolean actualizar(Empleado e);
    public boolean borrar(String id);
    public Empleado obtenerPorId(String id);
}

