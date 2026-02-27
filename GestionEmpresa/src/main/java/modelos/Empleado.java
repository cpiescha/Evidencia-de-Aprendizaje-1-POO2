/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author CAMILO
 */

public abstract class Empleado {
    private String documento;
    private String nombre;
    private double sueldoHora;
    private double horasTrabajadas;
    private Empresa empresa;

    public Empleado() {}

    public Empleado(String documento, String nombre, double sueldoHora, double horasTrabajadas, Empresa empresa) {
        this.documento = documento;
        this.nombre = nombre;
        this.sueldoHora = sueldoHora;
        this.horasTrabajadas = horasTrabajadas;
        this.empresa = empresa;
    }

    public String getDocumento() {
        return documento; }
    public void setDocumento(String documento) { 
        this.documento = documento; }

    public String getNombre() { 
        return nombre; }
    public void setNombre(String nombre) {
        this.nombre = nombre; }

    public double getSueldoHora() { 
        return sueldoHora; }
    public void setSueldoHora(double sueldoHora) {
        this.sueldoHora = sueldoHora; }

    public double getHorasTrabajadas() {
        return horasTrabajadas; }
    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas; }

    public Empresa getEmpresa() { 
        return empresa; }
    public void setEmpresa(Empresa empresa) { 
        this.empresa = empresa; }

    public double calcularSueldo() {
        return sueldoHora * horasTrabajadas;
    }

    @Override
    public String toString() {
        return "Documento: " + documento +
               " | Nombre: " + nombre +
               " | Sueldo/Hora: $" + sueldoHora +
               " | Horas: " + horasTrabajadas +
               " | Sueldo Total: $" + calcularSueldo() +
               " | Empresa: " + (empresa != null ? empresa.getNombre() : "Sin empresa") +
               " | Tipo: " + this.getClass().getSimpleName();
    }
}