/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controladores;

import excepciones.IdDuplicadaException;
import gestores.GestorListasBinario;
import gestores.GestorListasJSON;
import gestores.GestorListasTXT;
import gestores.IGestorArchivos;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import javafx.stage.Modality;
import javafx.stage.Stage;
import modelos.Atraccion;
import modelos.Fabricante;

/**
 * FXML Controller class
 *
 * @author Usuario
 */
public class VistaMainController implements Initializable {
    
    @FXML private ListView<Atraccion> listViewAtracciones;
    @FXML private Button btnAgregar, btnModificar, btnEliminar, btnAltaCapacidad, btnCostoTotal;
    
    private final IGestorArchivos<Fabricante> gestorFabricantes = new GestorListasJSON<>(Fabricante.class);
    private final IGestorArchivos<Atraccion> gestorAtracciones = new GestorListasBinario<>();
    private final IGestorArchivos<String> gestorAltaCapacidad = new GestorListasTXT();
    
    private static final File ARCHIVO_FABRICANTES = new File("fabricantes.json");
    private static final File ARCHIVO_ATRACCIONES = new File("atracciones.bin");
    private static final File ARCHIVO_ALTA_CAPACIDAD = new File("atracciones_alta_capacidad.txt");
    
    private static final int ALTA_CAPACIDAD = 50;
    
    private List<Fabricante> fabricantes;
    private List<Atraccion> atracciones;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            this.fabricantes = this.gestorFabricantes.cargar(ARCHIVO_FABRICANTES);
            this.atracciones = this.gestorAtracciones.cargar(ARCHIVO_ATRACCIONES);
            this.actualizarListView();
        } catch (IOException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error de carga", e.getMessage(), null);
        }
    }
    
    private void guardarAtracciones() {
        try {
            this.gestorAtracciones.guardar(ARCHIVO_ATRACCIONES, this.atracciones);
        } catch (IOException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error de guardado", e.getMessage(), null);
        }
    }
    
    private void actualizarListView() {
        this.listViewAtracciones.getItems().setAll(this.atracciones);
    }
    
    @FXML private void agregar() {
        Atraccion atraccionNueva = this.abrirFormulario(null);
        if (atraccionNueva == null) {
            return;
        }
        try {
            this.validarAtraccionDuplicada(atraccionNueva);
            this.atracciones.add(atraccionNueva);
            this.actualizarListView();
            this.guardarAtracciones();
        } catch (IdDuplicadaException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error por duplicado", e.getMessage(), null);
        }
    }
    
    @FXML private void modificar() {
        int indiceSeleccionado = this.listViewAtracciones.getSelectionModel().getSelectedIndex();
        if (indiceSeleccionado < 0 || indiceSeleccionado >= this.atracciones.size()) {
            this.mostrarAlerta(Alert.AlertType.WARNING, "Sin seleccionar", "Debe seleccionar una atraccion de la lista para modificar", null);
            return ;
        }
        
        Atraccion atraccionSeleccionada = this.atracciones.get(indiceSeleccionado);
        Atraccion atraccionModificada = this.abrirFormulario(atraccionSeleccionada);
        
        if (atraccionModificada == null) {
            return;
        }
        
        this.atracciones.set(indiceSeleccionado, atraccionModificada);
        this.actualizarListView();
        
        this.listViewAtracciones.getSelectionModel().clearSelection();
        this.listViewAtracciones.getSelectionModel().select(indiceSeleccionado);
        
        this.guardarAtracciones();
    }
    
    @FXML private void eliminar() {
        Atraccion atraccionSeleccionada = this.listViewAtracciones.getSelectionModel().getSelectedItem();
        if (atraccionSeleccionada == null) {
            this.mostrarAlerta(Alert.AlertType.WARNING, "Sin seleccion", "Debe seleccionar una atraccion de la lista para eliminar", null);
            return;
        }
        
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText("Desea borrar esta atraccion?");
        confirmacion.setContentText(atraccionSeleccionada.toString());

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            this.atracciones.remove(atraccionSeleccionada);
            this.actualizarListView();
            this.guardarAtracciones();
        }

    }
    
    @FXML private void verAltaCapacidad() {
        List<String> listaFiltrada = this.filtrarAltaCapacidad();
        try {
            this.gestorAltaCapacidad.guardar(ARCHIVO_ALTA_CAPACIDAD, listaFiltrada);
            List<String> lineasCargadas = this.gestorAltaCapacidad.cargar(ARCHIVO_ALTA_CAPACIDAD);
            this.abrirAltaCapacidad(listaFiltrada);
        } catch (IOException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error TXT", e.getMessage(), null);
        }
    }
    
    @FXML private void verCostoTotal() {
        String costoTotal = String.valueOf(this.calcularCostoTotal());
        this.mostrarAlerta(Alert.AlertType.INFORMATION, "Costo total de mantenimiento", "Total del costo de mantenimiento mensual:", "$" + costoTotal);
    }
    
    private Atraccion abrirFormulario(Atraccion atraccionExistente) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/vistaFormulario.fxml"));
            Parent root = loader.load();

            VistaFormularioController controller = loader.getController();
            controller.configurarDatos(fabricantes, atraccionExistente);

            Stage stage = new Stage();
            stage.setTitle(atraccionExistente == null ? "Agregar atraccion" : "Modificar atraccion");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            
            stage.showAndWait();
    
            return controller.getAtraccionLocal();
        } catch (IOException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir el formulario", e.getMessage(), null);
            return null;
        }
    }
    
    private void abrirAltaCapacidad(List<String> lista) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/vistaAltaCapacidad.fxml"));
            Parent root = loader.load();
            
            VistaAltaCapacidadController controller = loader.getController();
            controller.setAltaCapacidad(lista);
            
            Stage stage = new Stage();
            stage.setTitle("Atracciones de alta capacidad");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            
            stage.showAndWait();
            
        } catch (IOException e) {
            this.mostrarAlerta(Alert.AlertType.ERROR, "Error al abrir la ventana", e.getMessage(), null);
        }
    }

    private void validarAtraccionDuplicada(Atraccion atraccionAValidar) throws IdDuplicadaException {
        for (Atraccion a : this.atracciones) {
            if (a.getIdAtraccion() == atraccionAValidar.getIdAtraccion()) {
                throw new IdDuplicadaException("Ya existe una atraccion con la misma ID");
            }
        }
    }
    
    private List<String> filtrarAltaCapacidad() {
        List<String> listaAltaCapacidad;
        listaAltaCapacidad = this.atracciones.stream()
                .filter(a -> a.getCapacidadMaxima() >= ALTA_CAPACIDAD)
                .map(Atraccion::toString)
                .toList();
        
        return listaAltaCapacidad;
    }
    
    private double calcularCostoTotal() {
        double suma = 0.0;
        for (Atraccion a : this.atracciones) {
            suma += a.getCostoMantenimientoMensual();
        }
        return suma;
    }
    
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String header,String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(header);
        alert.setContentText(mensaje);
        alert.show();
    }
}
