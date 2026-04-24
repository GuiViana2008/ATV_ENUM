/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atv_enum;

public class Teste {
    
    public static void main(String[] args) {
        
        Carro c1 = new Carro("Porsche", "911", TipoCarro.ESPORTIVO);
        c1.info();
        
        Carro c2 = new Carro("HONDA", "FIT", TipoCarro.POPULAR);
        c2.info();
        
        Carro c3 = new Carro("FERRARI", "458 ITALIA", TipoCarro.ESPORTIVO);
        c3.info();
    }
}
