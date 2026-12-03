/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestores;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Usuario
 */
public class GestorListasJSON<T> implements IGestorArchivos<T> {
    private final Gson gson;
    private final Type tipoLista;

    public GestorListasJSON(Class<T> claseElemento) {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.tipoLista = TypeToken.getParameterized(List.class, claseElemento).getType();
    }
    
    @Override
    public void guardar(File archivo, List<T> lista) throws IOException {
        List<T> listaAGuardar = lista != null ? lista : new ArrayList<>();
        
        try (Writer writer = new FileWriter(archivo)) {
            gson.toJson(listaAGuardar, writer);
        } catch (JsonParseException e) {
            throw new IOException("No se pudo serializar a JSON", e);
        }
    }

    @Override
    public List<T> cargar(File archivo) throws IOException {
        if (!archivo.exists()) {
            return new ArrayList<>();
        }
        try (Reader reader = new FileReader(archivo)) {
            List<T> lista = gson.fromJson(reader, tipoLista);
            return lista != null ? lista : new ArrayList<>();
        } catch (JsonParseException e) {
            throw new IOException("El archivo json esta dañado.", e);
        }
    }
    
    
}
