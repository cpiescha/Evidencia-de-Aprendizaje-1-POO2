/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operaciones;

/**
 *
 * @author CAMILO
 */

import modelos.Empleado;
import java.util.List;
import java.util.ArrayList;

public class OperacionEmpleado implements IOperacionEmpleado {

    private final List<Empleado> empleados;

    public OperacionEmpleado() {
        empleados = new ArrayList<>();
    }

    @Override
    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        System.out.println("✔ Empleado '" + empleado.getNombre() + "' registrado correctamente.");
    }

    @Override
    public List<Empleado> consultarTodosEmpleados() {
        return empleados;
    }

    @Override
    public Empleado buscarEmpleadoPorDocumento(String documento) {
        for (Empleado emp : empleados) {
            if (emp.getDocumento().equalsIgnoreCase(documento)) {
                return emp;
            }
        }
        return null;
    }

    @Override
    public double calcularSueldoEmpleado(String documento) {
        Empleado emp = buscarEmpleadoPorDocumento(documento);
        if (emp != null) {
            return emp.calcularSueldo();
        }
        System.out.println("✘ Empleado con documento " + documento + " no encontrado.");
        return -1;
    }

    @Override
    public int contarEmpleadosPorEmpresa(String nitEmpresa) {
        int contador = 0;
        for (Empleado emp : empleados) {
            if (emp.getEmpresa() != null &&
                emp.getEmpresa().getNit().equalsIgnoreCase(nitEmpresa)) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public void mostrarTodosEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados.");
            return;
        }
        System.out.println("\n===== LISTA DE EMPLEADOS (" + empleados.size() + ") =====");
        for (int i = 0; i < empleados.size(); i++) {
            System.out.println((i + 1) + ". " + empleados.get(i).toString());
        }
        System.out.println("==========================================");
    }
}
