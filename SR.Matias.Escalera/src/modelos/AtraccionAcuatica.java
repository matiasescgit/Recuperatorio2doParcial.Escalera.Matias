/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

/**
 *
 * @author Usuario
 */
public class AtraccionAcuatica extends Atraccion {
    private double profundidadMaxima;

    public AtraccionAcuatica(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimientoMensual, int anioInstalacion, Fabricante fabricante, double profundidadMaxima) {
        super(idAtraccion, nombre, capacidadMaxima, costoMantenimientoMensual, anioInstalacion, fabricante);
        this.profundidadMaxima = profundidadMaxima;
    }

    public double getProfundidadMaxima() {
        return profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima) {
        this.profundidadMaxima = profundidadMaxima;
    }

    @Override
    public String getTipo() {
        return "Atraccion Acuatica";
    }

    @Override
    public String toString() {
        return "Tipo: " + this.getTipo()
                + " - " + super.toString()
                + " - Profundidad maxima: " + this.profundidadMaxima + " metros";
    }
    
    
}
