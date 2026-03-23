/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class PartyGames extends Juegos {
    private final int maxPlayers;
    
    public PartyGames(String id, String title, double basePrice, int stock, int maxPlayers) {
        super(id, title, basePrice, stock);
        this.maxPlayers = maxPlayers;
    }
    
    @Override
    public double calcularPrecioFinal(){
        if(maxPlayers > 8)
            return getBasePrice() * 0.95;
        return getBasePrice();
    }
}
