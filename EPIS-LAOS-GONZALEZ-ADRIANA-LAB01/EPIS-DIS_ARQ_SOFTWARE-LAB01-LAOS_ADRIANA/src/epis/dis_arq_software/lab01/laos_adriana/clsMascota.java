/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epis.dis_arq_software.lab01.laos_adriana;

/**
 *
 * @author alaos
 */
public abstract class clsMascota {
    private final String nombre;
    private final int edad;

    public clsMascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
    
    public abstract String hacerSonido();
}
