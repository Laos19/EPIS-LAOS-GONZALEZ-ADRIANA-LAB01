/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class TheMeepleTavern {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Juegos j1 = new StrategyGames("001", "Portal", 100, 5, 5);
        Juegos j2 = new PartyGames("002", "Minecraft", 50, 10, 10);
        Juegos j3 = new Expansion("003", "The Binding of Isaac Rebirth", 80, 3, "The Binding of Isaac");

        Client c1 = new Client("019", "Laos");
        Client c2 = new VipClients("010", "Hannie");
        Client c3 = new VipClients("000", "Extra");

        System.out.println("---- Venta Normal ----");
        Sale s1 = new Sale(j1, c1);
        s1.mostrarDetalle();

        System.out.println("\n---- Venta VIP ----");
        Sale s2 = new Sale(j2, c2);
        s2.mostrarDetalle();
        
        System.out.println("\n---- Venta VIP ----");
        Sale s3 = new Sale(j3, c3);
        s3.mostrarDetalle();
    }
    
}
