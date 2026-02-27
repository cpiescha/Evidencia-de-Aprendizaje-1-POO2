/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package operaciones;

/**
 *
 * @author CAMILO
 */

import modelos.Empresa;
import java.util.List;

public interface IOperacionEmpresa {
    void agregarEmpresa(Empresa empresa);
    List<Empresa> consultarTodasEmpresas();
    Empresa buscarEmpresaPorNit(String nit);
    void mostrarTodasEmpresas();
    int totalEmpresas();
}
