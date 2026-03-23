/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package the.meeple.tavern;

/**
 *
 * @author alaos
 */
public class VipClients extends Client {

    public VipClients(String dni, String nombre) {
        super(dni, nombre);
    }
    
    @Override
    public double calcularDescuento(double total){
        return total * 0.85;
    }
}
