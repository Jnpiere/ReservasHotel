/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.vo;

import java.util.ArrayList;
import java.util.Collection;

/**
 *
 * @author jusca
 */
public class HabitacionesVo {
    private int idHabitacion;
    private String tipo;
    private double precio;
    private int disponibilidad;
    private Collection<ReservasVo> itemsReservas = new ArrayList();

    public HabitacionesVo() {
    }

    public HabitacionesVo(int idHabitacion, String tipo, double precio, int disponibilidad) {
        this.idHabitacion = idHabitacion;
        this.tipo = tipo;
        this.precio = precio;
        this.disponibilidad = disponibilidad;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(int disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public Collection<ReservasVo> getItemsReservas() {
        return itemsReservas;
    }

    public void setItemsReservas(Collection<ReservasVo> itemsReservas) {
        this.itemsReservas = itemsReservas;
    }
    
    
}
