/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class Empleado extends Persona {

    private String idEmpleado;
    private double sueldo;

    public Empleado(String nombre, char genero, int edad, String direccion, String idPersona, String idEmpleado, double sueldo) {
        super(nombre, genero, edad, direccion, idPersona);
        this.idEmpleado = idEmpleado;
        this.sueldo = sueldo;
    }

    public String getIdEmpleado() {
        return idEmpleado;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

}
