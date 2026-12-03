/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controladores;

import excepciones.DatoInvalidoException;
import java.net.URL;
import java.time.Year;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import modelos.Atraccion;
import modelos.AtraccionAcuatica;
import modelos.AtraccionMecanica;
import modelos.Fabricante;

/**
 * FXML Controller class
 *
 * @author Usuario
 */
public class VistaFormularioController implements Initializable {
    
    @FXML private TextField txtId, txtNombre, txtCapacidadMaxima, txtCostoMensual, txtAnioInstalacion, txtVelocidadMaxima, txtProfundidadMaxima;
    @FXML private RadioButton rbMecanica, rbAcuatica;
    @FXML private ComboBox<Fabricante> cmbFabricantes;
    @FXML private Button btnAceptar, btnCancelar;
    @FXML private ToggleGroup tglTipo;
    
    private Atraccion atraccionLocal;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        rbMecanica.setSelected(true);
    }    

    public Atraccion getAtraccionLocal() {
        return atraccionLocal;
    }
    
    public void configurarDatos(List<Fabricante> fabricantes, Atraccion atraccionAEditar) {
        this.cmbFabricantes.getItems().setAll(fabricantes);
        
        // Agregacion
        if (atraccionAEditar == null) {
            this.txtId.setDisable(false);
            this.rbMecanica.setSelected(true);
            this.actualizarCamposPorTipo();
            return;
        }
        
        // Modificacion
        this.txtId.setText(String.valueOf(atraccionAEditar.getIdAtraccion()));
        this.txtId.setDisable(true);
        this.txtNombre.setText(atraccionAEditar.getNombre());
        this.txtCapacidadMaxima.setText(String.valueOf(atraccionAEditar.getCapacidadMaxima()));
        this.txtCostoMensual.setText(String.valueOf(atraccionAEditar.getCostoMantenimientoMensual()));
        this.txtAnioInstalacion.setText(String.valueOf(atraccionAEditar.getAnioInstalacion()));
        this.cmbFabricantes.getSelectionModel().select(atraccionAEditar.getFabricante());
        
        this.txtVelocidadMaxima.clear();
        this.txtProfundidadMaxima.clear();
        
        if (atraccionAEditar instanceof AtraccionMecanica mecanica) {
            this.rbMecanica.setSelected(true);
            this.txtVelocidadMaxima.setText(String.valueOf(mecanica.getVelocidadMaxima()));
        } else if (atraccionAEditar instanceof AtraccionAcuatica acuatica) {
            this.rbAcuatica.setSelected(true);
            this.txtProfundidadMaxima.setText(String.valueOf(acuatica.getProfundidadMaxima()));
        }
        this.actualizarCamposPorTipo();
        
    }
    
    @FXML private void aceptar() {
       try {
           this.atraccionLocal = this.validarYConstruirAtraccion();
           this.cerrarVentana();
       } catch (DatoInvalidoException e) {
           this.mostrarAlerta(Alert.AlertType.ERROR, "Error de validacion", e.getMessage(), null);
       }
    }
    
    @FXML private void cancelar() {
        this.atraccionLocal = null;
        this.cerrarVentana();
    }
    
    @FXML private void actualizarCamposPorTipo() {
        boolean esMecanica = this.rbMecanica.isSelected();
        
        this.txtVelocidadMaxima.setDisable(!esMecanica);
        if (!esMecanica) {
            this.txtVelocidadMaxima.clear();
        }
        
        this.txtProfundidadMaxima.setDisable(esMecanica);
        if (esMecanica) {
            this.txtProfundidadMaxima.clear();
        }
    }
    
    private Atraccion validarYConstruirAtraccion() throws DatoInvalidoException {

        int idAtraccion;
        int capacidadMaxima;
        double costoMantenimiento;
        int anioInstalacion;

        try {
            idAtraccion = Integer.parseInt(this.txtId.getText().trim());
            if (idAtraccion <= 0) {
                throw new DatoInvalidoException("El ID no puede ser negativo");
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Debe ingresar un valor numerico para el ID");
        }

        String nombre = this.txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            throw new DatoInvalidoException("El campo 'Nombre' no puede estar vacio");
        }

        try {
            capacidadMaxima = Integer.parseInt(this.txtCapacidadMaxima.getText().trim());
            if (capacidadMaxima <= 0) {
                throw new DatoInvalidoException("La capacidad no puede ser menor a 0");
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Debe ingresar un valor numerico para la capacidad maxima");
        }

        try {
            costoMantenimiento = Double.parseDouble(this.txtCostoMensual.getText().trim());
            if (costoMantenimiento <= 0) {
                throw new DatoInvalidoException("El costo de mantenimiento no puede ser menor a 0");
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Debe ingresar un valor numerico para el costo de mantenimiento");
        }

        try {
            anioInstalacion = Integer.parseInt(this.txtAnioInstalacion.getText().trim());
            if (anioInstalacion < 1800 || anioInstalacion > Year.now().getValue()) {
                throw new DatoInvalidoException("Debe ingresar un anio entre 1800 y el anio actual");
            }
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException("Debe ingresar un valor numerico para el anio de instalacion");
        }

        Fabricante fabricante = this.cmbFabricantes.getSelectionModel().getSelectedItem();
        if (fabricante == null) {
            throw new DatoInvalidoException("Debe seleccionar un fabricante");
        }

        if (this.rbMecanica.isSelected()) {
            double velocidadMaxima;
            try {
                velocidadMaxima = Double.parseDouble(this.txtVelocidadMaxima.getText().trim());
                if (velocidadMaxima <= 0) {
                    throw new DatoInvalidoException("La velocidad maxima no puede ser menor a 0");
                }
            } catch (NumberFormatException e) {
                throw new DatoInvalidoException("Debe ingresar un valor numerico para la velocidad maxima");
            }
            
            return new AtraccionMecanica(idAtraccion, nombre, capacidadMaxima, costoMantenimiento, anioInstalacion, fabricante, velocidadMaxima);
        } else {
            double profundidadMaxima;
            try {
                profundidadMaxima = Double.parseDouble(this.txtProfundidadMaxima.getText().trim());
                if (profundidadMaxima <= 0) {
                    throw new DatoInvalidoException("La profundidad maxima no puede ser menor a 0");
                }
            } catch (NumberFormatException e) {
                throw new DatoInvalidoException("Debe ingresar un numero valido para la profundidad maxima");
            }
            
            return new AtraccionAcuatica(idAtraccion, nombre, capacidadMaxima, costoMantenimiento, anioInstalacion, fabricante, profundidadMaxima);
        }
    }
    
    private void cerrarVentana() {
        Stage stage = (Stage) this.btnAceptar.getScene().getWindow();
        stage.close();
    }
    
    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String header, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(header);
        alert.setContentText(mensaje);
        alert.show();
    }
}
