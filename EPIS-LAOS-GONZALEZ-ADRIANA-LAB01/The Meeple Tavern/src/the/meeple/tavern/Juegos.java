/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public abstract class Juegos {
    private final String id;
    private final String title;
    private final double basePrice;
    private int stock;

    public Juegos(String id, String title, double basePrice, int stock) {
        this.id = id;
        this.title = title;
        this.basePrice = basePrice;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getStock() {
        return stock;
    }
    
    public abstract double calcularPrecioFinal();
    
    public void vender(){
        if (stock > 0) stock--;
    }
}
