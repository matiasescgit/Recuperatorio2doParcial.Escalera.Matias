/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package gestores;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author Usuario
 */
public interface IGestorArchivos<T> {
    void guardar(File archivo, List<T> lista) throws IOException;
    List<T> cargar(File archivo) throws IOException;
}
