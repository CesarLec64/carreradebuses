/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Checha
 */
import javax.swing.JLabel;

public class Carro {
    private String nombre;
    private int velocidad;
    private JLabel grafico;  // para mover el carro en pantalla

    public Carro(String nombre, int velocidad, JLabel grafico) {
        this.nombre = nombre;
        this.velocidad = velocidad;
        this.grafico = grafico;
    }

    public void mover() {
        int x = grafico.getX() + velocidad;
        grafico.setLocation(x, grafico.getY());
    }

    public JLabel getGrafico() {
        return grafico;
    }

    public String getNombre() {
        return nombre;
    }
}
