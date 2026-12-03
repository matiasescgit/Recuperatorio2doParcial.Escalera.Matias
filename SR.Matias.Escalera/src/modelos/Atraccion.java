/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelos;

import java.io.Serializable;

/**
 *
 * @author Usuario
 */
public abstract class Atraccion implements Serializable{
    private static final long serialVersionUID = 1L;
    
    protected int idAtraccion;
    protected String nombre;
    protected int capacidadMaxima;
    protected double costoMantenimientoMensual;
    protected int anioInstalacion;
    protected Fabricante fabricante;

    public Atraccion(int idAtraccion, String nombre, int capacidadMaxima, double costoMantenimientoMensual, int anioInstalacion, Fabricante fabricante) {
        this.idAtraccion = idAtraccion;
        this.nombre = nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimientoMensual = costoMantenimientoMensual;
        this.anioInstalacion = anioInstalacion;
        this.fabricante = fabricante;
    }

    public int getIdAtraccion() {
        return idAtraccion;
    }

    public void setIdAtraccion(int idAtraccion) {
        this.idAtraccion = idAtraccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public double getCostoMantenimientoMensual() {
        return costoMantenimientoMensual;
    }

    public void setCostoMantenimientoMensual(double costoMantenimientoMensual) {
        this.costoMantenimientoMensual = costoMantenimientoMensual;
    }

    public int getAnioInstalacion() {
        return anioInstalacion;
    }

    public void setAnioInstalacion(int anioInstalacion) {
        this.anioInstalacion = anioInstalacion;
    }

    public Fabricante getFabricante() {
        return fabricante;
    }

    public void setFabricante(Fabricante fabricante) {
        this.fabricante = fabricante;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + this.idAtraccion;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Atraccion)) {
            return false;
        }
        final Atraccion other = (Atraccion) obj;
        return this.idAtraccion == other.idAtraccion;
    }
    
    public abstract String getTipo();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        
        sb.append("ID: ").append(this.idAtraccion);
        sb.append(" - Nombre: ").append(this.nombre);
        sb.append(" - Capacidad maxima: ").append(this.capacidadMaxima).append(" personas");
        sb.append(" - Costo de mantenimiento mensual: $").append(this.costoMantenimientoMensual);
        sb.append(" - Anio de instalacion: ").append(this.anioInstalacion);
        sb.append(" - Fabricante: ").append(this.fabricante);
        
        return sb.toString();
    }

}
