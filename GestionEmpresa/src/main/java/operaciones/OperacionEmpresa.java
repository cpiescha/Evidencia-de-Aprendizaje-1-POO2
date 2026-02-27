/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operaciones;

/**
 *
 * @author CAMILO
 */


import modelos.Empresa;
import java.util.List;
import java.util.ArrayList;

public class OperacionEmpresa implements IOperacionEmpresa {

    private List<Empresa> empresas;

    public OperacionEmpresa() {
        empresas = new ArrayList<>();
    }

    @Override
    public void agregarEmpresa(Empresa empresa) {
        empresas.add(empresa);
        System.out.println("✔ Empresa '" + empresa.getNombre() + "' registrada correctamente.");
    }

    @Override
    public List<Empresa> consultarTodasEmpresas() {
        return empresas;
    }

    @Override
    public Empresa buscarEmpresaPorNit(String nit) {
        for (Empresa e : empresas) {
            if (e.getNit().equalsIgnoreCase(nit)) {
                return e;
            }
        }
        return null;
    }

    @Override
    public void mostrarTodasEmpresas() {
        if (empresas.isEmpty()) {
            System.out.println("No hay empresas registradas.");
            return;
        }
        System.out.println("\n===== LISTA DE EMPRESAS (" + empresas.size() + ") =====");
        for (int i = 0; i < empresas.size(); i++) {
            System.out.println((i + 1) + ". " + empresas.get(i).toString());
        }
        System.out.println("=========================================");
    }

    @Override
    public int totalEmpresas() {
        return empresas.size();
    }
}
