/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class Expansion extends Juegos {
    private final String juegoBase;
    
    public Expansion(String id, String title, double basePrice, int stock, String juegoBase) {
        super(id, title, basePrice, stock);
        this.juegoBase = juegoBase;
    }
    
    @Override
    public double calcularPrecioFinal(){
        return getBasePrice() * 0.5;
    }
}
