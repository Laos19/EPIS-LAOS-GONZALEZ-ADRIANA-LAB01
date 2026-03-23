/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package epis.dis_arq_software.lab01.laos_adriana;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author alaos
 */
public class clsDueno {

    private List<clsMascota> mascotas;
    
    public clsDueno() {
        this.mascotas = new ArrayList<>();
    }
    
    public void agregarMascota(clsMascota mascota){
        if(mascota != null) {
            this.mascotas.add(mascota);
        }
    }
    
    public void mostrarMascotas() {
        System.out.println( "Lista de mascotas del dueño: ");
        for (clsMascota mascota: mascotas) {
            System.out.println( mascota.hacerSonido());
        }
    }
    
}
