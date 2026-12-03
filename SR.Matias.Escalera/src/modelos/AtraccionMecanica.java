/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author Usuario
 */
public class AtraccionMecanica extends Atraccion {
    private double velocidadMaxima;

    public AtraccionMecanica(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimientoMensual, int anioInstalacion, Fabricante fabricante, double velocidadMaxima) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, anioInstalacion, fabricante);
        this.velocidadMaxima = velocidadMaxima;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public String getTipo() {
        return "Atraccion Mecanica";
    }

    @Override
    public String toString() {
        return "Tipo: " + this.getTipo()
                + " - " + super.toString()
                + " - Velocidad maxima: " + this.velocidadMaxima + " km/h";
    }
    
}
