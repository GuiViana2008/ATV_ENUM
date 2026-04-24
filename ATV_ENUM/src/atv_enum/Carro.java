/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atv_enum;

public class Carro {
    
    private String marca;
    private String modelo;
    private TipoCarro tipo;
    
    public carro( String marca, String modelo, TipoCarro tipo ){
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
    }
    
    public void info(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo: " + tipo);
    }
}
