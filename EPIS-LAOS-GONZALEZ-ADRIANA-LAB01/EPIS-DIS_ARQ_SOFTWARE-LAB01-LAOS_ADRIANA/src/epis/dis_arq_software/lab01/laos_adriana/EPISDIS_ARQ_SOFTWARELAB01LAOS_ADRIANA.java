/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package epis.dis_arq_software.lab01.laos_adriana;

/**
 *
 * @author alaos
 */
public class EPISDIS_ARQ_SOFTWARELAB01LAOS_ADRIANA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        clsDueno dueno = new clsDueno();
        
        clsMascota mascota1 = new clsPerro("Yayo", 12);
        clsMascota mascota2 = new clsGato("Michi", 2);
        
        dueno.agregarMascota(mascota2);
        dueno.agregarMascota(mascota1);
        
        dueno.mostrarMascotas();
    }
    
}
