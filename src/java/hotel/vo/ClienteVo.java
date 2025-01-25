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
public class ClienteVo {
    private int idCliente;
    private String nombreCliente;
    private int contacto;
    private String direccion;
    private Collection<ReservasVo> itemsReservas = new ArrayList();

    public ClienteVo() {
    }

    public ClienteVo(int idCliente, String nombreCliente, int contacto, String direccion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.contacto = contacto;
        this.direccion = direccion;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public int getContacto() {
        return contacto;
    }

    public void setContacto(int contacto) {
        this.contacto = contacto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Collection<ReservasVo> getItemsReservas() {
        return itemsReservas;
    }

    public void setItemsReservas(Collection<ReservasVo> itemsReservas) {
        this.itemsReservas = itemsReservas;
    }



    
}
