/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class GestorListasTXT implements IGestorArchivos<String>{
    
    @Override
    public void guardar(File archivo, List<String> lista) throws IOException {
        List<String> listaAGuardar = lista != null ? lista : new ArrayList<>();
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (String linea : listaAGuardar) {
                bw.write(linea != null ? linea : "");
                bw.newLine();
            }
        } 
    }
    
    @Override
    public List<String> cargar(File archivo) throws IOException {
        if (!archivo.exists()) {
            throw new IOException("El archivo no existe");
        }
        List<String> retorno = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                retorno.add(linea);
            }
        }
        return retorno;
    }
    
    public String cargarComoString(File archivo) throws IOException {
        if (!archivo.exists()) {
            throw new IOException("El archivo no existe");
        }
        StringBuilder contenido = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                contenido.append(linea).append(System.lineSeparator());
            }
        }
        return contenido.toString();
    }
}
