/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controladores;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Usuario
 */
public class VistaAltaCapacidadController implements Initializable {

    @FXML private ListView<String> listViewAltaCapacidad;
    @FXML private Button btnCerrar;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    
    public void setAltaCapacidad(List<String> listaAltaCapacidad) {
        this.listViewAltaCapacidad.getItems().setAll(listaAltaCapacidad);
    }
    
    @FXML private void cerrar() {
        Stage stage = (Stage) this.btnCerrar.getScene().getWindow();
        stage.close();
    }
}
