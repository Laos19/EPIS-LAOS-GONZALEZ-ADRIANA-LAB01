/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epis.dis_arq_software.lab01.laos_adriana;

/**
 *
 * @author alaos
 */
public class clsGato extends clsMascota {

    public clsGato(String nombre, int edad) {
        super(nombre, edad);
    }
    
    
    @Override
    public String hacerSonido() {
        return this.getNombre() + " hace meow";
    }
    
    public String trepar() {
        return this.getNombre() + " está trepando ";
    }
}
