/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel.vo;

import java.util.Date;

/**
 *
 * @author jusca
 */
public class ReservasVo {
    private int id;
    private Date fechaInicio;
    private Date fechaFin;
    private ClienteVo cliente;
    private HabitacionesVo habitaciones;

    public ReservasVo() {
    }

    public ReservasVo(int id, Date fechaInicio, Date fechaFin, ClienteVo cliente, HabitacionesVo habitaciones) {
        this.id = id;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.cliente = cliente;
        this.habitaciones = habitaciones;
    }

    @Override
    public String toString() {
        return "ReservasVo{" + "id=" + id + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", cliente=" + cliente.getNombreCliente() + ", habitaciones=" + habitaciones.getDisponibilidad() + '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public ClienteVo getCliente() {
        return cliente;
    }

    public void setCliente(ClienteVo cliente) {
        this.cliente = cliente;
    }

    public HabitacionesVo getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(HabitacionesVo habitaciones) {
        this.habitaciones = habitaciones;
    }
    
    
}
