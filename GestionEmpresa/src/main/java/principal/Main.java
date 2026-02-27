/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author CAMILO
 */

import javax.swing.JOptionPane;
import modelos.*;
import operaciones.IOperacionEmpleado;
import operaciones.IOperacionEmpresa;
import operaciones.OperacionEmpleado;
import operaciones.OperacionEmpresa;
import java.util.List;

public class Main {

    // Objetos para manejar las operaciones de empresa y empleado
    static IOperacionEmpresa opEmpresa = new OperacionEmpresa();
    static IOperacionEmpleado opEmpleado = new OperacionEmpleado();

    public static void main(String[] args) {

        String opcion = "";

        // El menu se repite hasta que el usuario elija salir
        while (!opcion.equals("0")) {

            opcion = JOptionPane.showInputDialog(
                "---- MENU PRINCIPAL ----\n" +
                "1. Registrar empresa\n" +
                "2. Ver todas las empresas\n" +
                "3. Registrar empleado\n" +
                "4. Ver todos los empleados\n" +
                "5. Buscar empleado por documento\n" +
                "6. Calcular sueldo de un empleado\n" +
                "7. Contar empleados de una empresa\n" +
                "0. Salir\n\n" +
                "Ingrese una opcion:"
            );

            // Si el usuario cierra la ventana, salimos
            if (opcion == null) break;

            switch (opcion) {
                case "1": registrarEmpresa();           break;
                case "2": verEmpresas();                break;
                case "3": registrarEmpleado();          break;
                case "4": verEmpleados();               break;
                case "5": buscarEmpleado();             break;
                case "6": calcularSueldo();             break;
                case "7": contarEmpleadosPorEmpresa();  break;
                case "0": JOptionPane.showMessageDialog(null, "Hasta luego!"); break;
                default:  JOptionPane.showMessageDialog(null, "Opcion no valida."); break;
            }
        }
    }

    // -------------------------------------------------------
    // METODOS DE EMPRESA
    // -------------------------------------------------------

    static void registrarEmpresa() {

    String nit    = JOptionPane.showInputDialog("NIT de la empresa:");
    String nombre = JOptionPane.showInputDialog("Nombre de la empresa:");
    String dir    = JOptionPane.showInputDialog("Direccion:");
    String ciudad = JOptionPane.showInputDialog("Ciudad:");

    String[] tipos = {"Empresa General", "Empresa de Desarrollo"};
    int tipo = JOptionPane.showOptionDialog(null, "Tipo de empresa:",
               "Tipo", 0, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);

    Empresa empresa;

    if (tipo == 1) {
        // Usamos constructor vacio y asignamos con setters
        EmpresaDesarrollo ed = new EmpresaDesarrollo();
        ed.setNit(nit);
        ed.setNombre(nombre);
        ed.setDireccion(dir);
        ed.setCiudad(ciudad);
        empresa = ed;
    } else {
        Empresa e = new Empresa();
        e.setNit(nit);
        e.setNombre(nombre);
        e.setDireccion(dir);
        e.setCiudad(ciudad);
        empresa = e;
    }

    opEmpresa.agregarEmpresa(empresa);
    JOptionPane.showMessageDialog(null, "Empresa registrada con exito!");
}

    static void verEmpresas() {

        List<Empresa> lista = opEmpresa.consultarTodasEmpresas();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empresas registradas.");
            return;
        }

        // Construimos un texto con todas las empresas
        String texto = "---- EMPRESAS ----\n\n";
        for (int i = 0; i < lista.size(); i++) {
            texto += (i + 1) + ". " + lista.get(i).toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

    // -------------------------------------------------------
    // METODOS DE EMPLEADO
    // -------------------------------------------------------

    static void registrarEmpleado() {

        List<Empresa> listaEmpresas = opEmpresa.consultarTodasEmpresas();

        // No se puede registrar un empleado sin empresas
        if (listaEmpresas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Primero registre una empresa.");
            return;
        }

        // Mostramos las empresas disponibles para que el usuario elija
        String[] nombresEmpresas = new String[listaEmpresas.size()];
        for (int i = 0; i < listaEmpresas.size(); i++) {
            nombresEmpresas[i] = listaEmpresas.get(i).getNit() + " - " + listaEmpresas.get(i).getNombre();
        }

        String seleccion = (String) JOptionPane.showInputDialog(null,
            "Seleccione la empresa del empleado:",
            "Empresa", JOptionPane.QUESTION_MESSAGE, null, nombresEmpresas, nombresEmpresas[0]);

        if (seleccion == null) return;

        // Buscamos el objeto Empresa que corresponde a la seleccion
        Empresa empresaDelEmpleado = null;
        for (Empresa e : listaEmpresas) {
            if (seleccion.startsWith(e.getNit())) {
                empresaDelEmpleado = e;
            }
        }

        // Pedimos los datos del empleado
        String doc    = JOptionPane.showInputDialog("Documento:");
        String nombre = JOptionPane.showInputDialog("Nombre:");
        double sueldo = Double.parseDouble(JOptionPane.showInputDialog("Sueldo por hora:"));
        double horas  = Double.parseDouble(JOptionPane.showInputDialog("Horas trabajadas:"));

        // Preguntamos el tipo de empleado
        String[] tipos = {"Desarrollador", "Gestor de Proyectos", "Admin"};
        int tipo = JOptionPane.showOptionDialog(null, "Tipo de empleado:",
                   "Tipo", 0, JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);

        // Creamos el empleado segun el tipo y asignamos sus datos con setters
        Empleado empleado;

        switch (tipo) {
            case 0:
                Desarrollador d = new Desarrollador();
                d.setDocumento(doc);
                d.setNombre(nombre);
                d.setSueldoHora(sueldo);
                d.setHorasTrabajadas(horas);
                d.setEmpresa(empresaDelEmpleado);
                empleado = d;
                break;
            case 1:
                String area = JOptionPane.showInputDialog("Area del gestor:");
                GestorProyectos g = new GestorProyectos();
                g.setDocumento(doc);
                g.setNombre(nombre);
                g.setSueldoHora(sueldo);
                g.setHorasTrabajadas(horas);
                g.setEmpresa(empresaDelEmpleado);
                g.setArea(area);
                empleado = g;
                break;
            default:
                Admin a = new Admin();
                a.setDocumento(doc);
                a.setNombre(nombre);
                a.setSueldoHora(sueldo);
                a.setHorasTrabajadas(horas);
                a.setEmpresa(empresaDelEmpleado);
                empleado = a;
                break;
        }

        // Guardamos el empleado
        opEmpleado.agregarEmpleado(empleado);
        JOptionPane.showMessageDialog(null, "Empleado registrado con exito!");
    }

    static void verEmpleados() {

        List<Empleado> lista = opEmpleado.consultarTodosEmpleados();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empleados registrados.");
            return;
        }

        // Construimos un texto con todos los empleados
        String texto = "---- EMPLEADOS ----\n\n";
        for (int i = 0; i < lista.size(); i++) {
            texto += (i + 1) + ". " + lista.get(i).toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

    static void buscarEmpleado() {

        String doc = JOptionPane.showInputDialog("Ingrese el documento a buscar:");

        Empleado emp = opEmpleado.buscarEmpleadoPorDocumento(doc);

        if (emp != null) {
            JOptionPane.showMessageDialog(null, "Empleado encontrado:\n\n" + emp.toString());
        } else {
            JOptionPane.showMessageDialog(null, "No se encontro ningun empleado con ese documento.");
        }
    }

    static void calcularSueldo() {

        String doc = JOptionPane.showInputDialog("Ingrese el documento del empleado:");

        Empleado emp = opEmpleado.buscarEmpleadoPorDocumento(doc);

        if (emp != null) {
            double totalSueldo = opEmpleado.calcularSueldoEmpleado(doc);
            JOptionPane.showMessageDialog(null,
                "Empleado: " + emp.getNombre() + "\n" +
                "Sueldo por hora: $" + emp.getSueldoHora() + "\n" +
                "Horas trabajadas: " + emp.getHorasTrabajadas() + "\n" +
                "Sueldo total: $" + totalSueldo
            );
        } else {
            JOptionPane.showMessageDialog(null, "No se encontro ningun empleado con ese documento.");
        }
    }

    static void contarEmpleadosPorEmpresa() {

        List<Empresa> listaEmpresas = opEmpresa.consultarTodasEmpresas();

        if (listaEmpresas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay empresas registradas.");
            return;
        }

        // Mostramos las empresas para que el usuario elija una
        String[] nombresEmpresas = new String[listaEmpresas.size()];
        for (int i = 0; i < listaEmpresas.size(); i++) {
            nombresEmpresas[i] = listaEmpresas.get(i).getNit() + " - " + listaEmpresas.get(i).getNombre();
        }

        String seleccion = (String) JOptionPane.showInputDialog(null,
            "Seleccione la empresa:",
            "Empresa", JOptionPane.QUESTION_MESSAGE, null, nombresEmpresas, nombresEmpresas[0]);

        if (seleccion == null) return;

        // Buscamos la empresa seleccionada y contamos sus empleados
        for (Empresa e : listaEmpresas) {
            if (seleccion.startsWith(e.getNit())) {
                int total = opEmpleado.contarEmpleadosPorEmpresa(e.getNit());
                JOptionPane.showMessageDialog(null,
                    "Empresa: " + e.getNombre() + "\n" +
                    "Total de empleados: " + total
                );
            }
        }
    }
}
