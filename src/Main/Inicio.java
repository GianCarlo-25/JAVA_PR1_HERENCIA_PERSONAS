/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Date;

import Model.Persona;
import Model.Cliente;
import Model.Empleado;

public class Inicio {

    private static ArrayList<Persona> personas = new ArrayList<>();

    public static String comprobarIdPersonaExiste() {
        Scanner scanner = new Scanner(System.in);
        String idPersona = scanner.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                return null;
            }
        }
        return idPersona;
    }

    public static String comprobarIdPersona() {
        Scanner scanner = new Scanner(System.in);
        String idPersona = scanner.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                return idPersona;
            }
        }
        return null;
    }

    public static int menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Menu Principal ---");
        System.out.println("1. Dar de alta");
        System.out.println("2. Dar de baja");
        System.out.println("3. Modificar");
        System.out.println("4. Mostrar");
        System.out.println("5. Buscar");
        System.out.println("6. Salir");
        System.out.println("--------------------");

        System.out.print("Ingrese una opcion: ");
        int opc = scanner.nextInt();
        return opc;
    }

    public static void main(String[] args) {
        int opc;

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    darAlta();
                    break;
                case 2:
                    darBaja();
                    break;
                case 3:
                    modificar();
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    buscar();
                    break;
                case 6:
                    System.out.println("El programa ha finalizado.");
                    break;
                default:
                    System.err.println("Error");
                    break;
            }
        } while (opc != 6);
    }

    public static void darAlta() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Genero (M/F): ");
        char genero = scanner.next().charAt(0);
        System.out.println("Edad: ");
        int edad = scanner.nextInt();
        System.out.println("Direccion: ");
        String direccion = scanner.nextLine();
        System.out.println("ID de la persona: ");
        String idPersona = comprobarIdPersonaExiste();
        if (idPersona == null) {
            System.out.println("ID de la persona ya esta registrada.");
            return;
        }

        System.out.println("Quieres dar alta (Cliente/Empleado): ");
        String tipoPersona = scanner.nextLine().toLowerCase();
        switch (tipoPersona) {
            case "cliente":
                System.out.println("ID del cliente: ");
                String idCliente = scanner.nextLine();
                Date fechaRegistro = new Date();
                System.out.println("Es VIP (true/false):");
                boolean vip = scanner.nextBoolean();

                personas.add(new Cliente(nombre, genero, edad, direccion, idPersona, idCliente, fechaRegistro, vip));

                break;
            case "empleado":
                System.out.println("ID del empleado: ");
                String idEmpleado = scanner.nextLine();
                System.out.println("Sueldo:");
                double sueldo = scanner.nextDouble();

                personas.add(new Empleado(nombre, genero, edad, direccion, idPersona, idEmpleado, sueldo));

                break;
            default:
                System.err.println("Error. Seleccion incorrecta.");
                darAlta();
                break;
        }
    }

    public static void darBaja() {
        System.out.println("ID de la persona que quieres dar la baja: ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("No existe el ID de la persona.");
            return;
        }
        for (Persona persona : personas) {
            if (persona.getIdPersona().equals(idPersona)) {
                personas.remove(persona);
                break;
            }
        }
    }

    public static void modificar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("ID de la persona que quieres modificar: ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("No existe el ID de la persona.");
            return;
        }
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Genero (M/F): ");
        char genero = scanner.next().charAt(0);
        System.out.println("Edad: ");
        int edad = scanner.nextInt();
        System.out.println("Direccion: ");
        String direccion = scanner.nextLine();

        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                persona.setNombre(nombre);
                persona.setGenero(genero);
                persona.setEdad(edad);
                persona.setDireccion(direccion);
                int index = personas.indexOf(persona);
                personas.set(index, persona);
                break;
            }
        }
    }

    public static void mostrar() {
        System.out.println("ID de la persona que quieres mostrar: ");
        String idPersona = comprobarIdPersona();
        if (idPersona == null) {
            System.out.println("No existe el ID de la persona.");
            return;
        }
        for (Persona persona : personas) {
            if (persona.getIdPersona().equalsIgnoreCase(idPersona)) {
                System.out.println("--------------------");
                System.out.println("Nombre: " + persona.getNombre());
                System.out.println("Genero: " + persona.getGenero());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Direccion: " + persona.getDireccion());
                System.out.println("--------------------");
                break;
            }
        }
    }

    public static void buscar() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre de la persona que quieres buscar: ");
        String nombre = scanner.nextLine();
        boolean existe = false;

        for (Persona persona : personas) {
            if (persona.getNombre().equalsIgnoreCase(nombre)) {
                existe = true;
                System.out.println("--------------------");
                System.out.println("Nombre: " + nombre);
                System.out.println("Genero: " + persona.getGenero());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Direccion: " + persona.getDireccion());
                System.out.println("--------------------");
                break;
            }
        }
        if (!existe) {
            System.out.println("No existe la persona.");
        }
    }
}
