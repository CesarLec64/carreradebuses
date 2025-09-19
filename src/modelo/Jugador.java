/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Checha
 */
public class Jugador {
    private String nombre;
    private Carro carro;

    public Jugador(String nombre, Carro carro) {
        this.nombre = nombre;
        this.carro = carro;
    }

    public String getNombre() {
        return nombre;
    }

    public Carro getCarro() {
        return carro;
    }
}
