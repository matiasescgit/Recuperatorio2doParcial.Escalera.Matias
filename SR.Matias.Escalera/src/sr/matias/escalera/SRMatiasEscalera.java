/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sr.matias.escalera;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 *
 * @author Usuario
 */
public class SRMatiasEscalera extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/vistas/vistaMain.fxml"));
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            stage.setTitle("Sistema de Gestión de Parque de Diversiones");
            stage.setScene(scene);
            stage.show();
            
        } catch (Exception e) {
            System.out.println("Error al cargar la vista: " + e.getMessage());
        }
    }
    
    public static void main(String[] args) {
        Application.launch(args);
    }
    
}
