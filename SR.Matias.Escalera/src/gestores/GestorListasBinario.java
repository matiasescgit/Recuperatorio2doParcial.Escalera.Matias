/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class GestorListasBinario<T extends Serializable> implements IGestorArchivos<T> {

    @Override
    public void guardar(File archivo, List<T> lista) throws IOException {
        List<T> listaAGuardar = lista != null ? lista : new ArrayList<>();
        
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(archivo))) {
            out.writeObject(listaAGuardar);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<T> cargar(File archivo) throws IOException {
        if (!archivo.exists()) {
            return new ArrayList<>();
        }
        
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(archivo))) {
            Object objeto = in.readObject();
            if (objeto instanceof List<?>) {
                return new ArrayList<>((List<T>) objeto);
            } else {
                throw new IOException("El archivo no contiene una lista valida.");
            }
        } catch (ClassNotFoundException e) {
            throw new IOException("No se encontro la clase.", e);
        }
    }
    
}
