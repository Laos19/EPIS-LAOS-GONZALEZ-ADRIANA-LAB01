/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class Sale {
    
    private Juegos juegos;
    private Client client;
    private double total;

    public Sale(Juegos juegos, Client client) {
        this.juegos = juegos;
        this.client = client;
        calcularTotal();
    }

    public void calcularTotal() {
        double precio = juegos.calcularPrecioFinal();
        total = client.calcularDescuento(precio);
        juegos.vender();
    }

    public void mostrarDetalle() {
        System.out.println("Cliente: " + client.getNombre());
        System.out.println("Juego: " + juegos.getTitle());
        System.out.println("Total: S/ " + total);
    }
}

