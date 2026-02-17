/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

public class Cliente extends Persona {

    private String idCliente;
    private Date fechaRegistro;
    private boolean vip;

    public Cliente(String nombre, char genero, int edad, String direccion, String idPersona, String idCliente, Date fechaRegistro, boolean vip) {
        super(nombre, genero, edad, direccion, idPersona);
        this.idCliente = idCliente;
        this.fechaRegistro = fechaRegistro;
        this.vip = vip;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }
}
