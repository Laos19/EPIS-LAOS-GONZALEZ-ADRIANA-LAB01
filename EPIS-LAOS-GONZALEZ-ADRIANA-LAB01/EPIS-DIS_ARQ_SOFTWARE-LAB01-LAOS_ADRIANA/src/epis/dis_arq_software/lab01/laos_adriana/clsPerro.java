/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epis.dis_arq_software.lab01.laos_adriana;

/**
 *
 * @author alaos
 */
public class clsPerro extends clsMascota {

    public clsPerro(String nombre, int edad) {
        super(nombre, edad);
    }
    
    @Override
    public String hacerSonido() {
        return this.getNombre() + " hace wof";
    }
    
    public String traerPelota() {
        return this.getNombre() + " está trayendo la pelota ";
    }
}
