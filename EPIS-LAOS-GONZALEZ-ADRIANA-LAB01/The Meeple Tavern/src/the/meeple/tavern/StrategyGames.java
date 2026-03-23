/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class StrategyGames extends Juegos {
    private final int complejidad;

    public StrategyGames(String id, String title, double basePrice, int stock, int complejidad) {
        super(id, title, basePrice, stock);
        this.complejidad = complejidad;
    }
    
    @Override
    public double calcularPrecioFinal(){
        if( complejidad > 4 )
            return getBasePrice() * 1.10;
        return  getBasePrice();
    }
}
