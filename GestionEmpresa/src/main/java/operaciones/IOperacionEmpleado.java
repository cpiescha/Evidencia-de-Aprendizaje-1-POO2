/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package operaciones;

/**
 *
 * @author CAMILO
 */

import modelos.Empleado;
import java.util.List;

public interface IOperacionEmpleado {
    void agregarEmpleado(Empleado empleado);
    List<Empleado> consultarTodosEmpleados();
    Empleado buscarEmpleadoPorDocumento(String documento);
    double calcularSueldoEmpleado(String documento);
    int contarEmpleadosPorEmpresa(String nitEmpresa);
    void mostrarTodosEmpleados();
}