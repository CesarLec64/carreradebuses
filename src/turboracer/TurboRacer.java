/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package turboracer;

/**
 *
 * @author Checha
 */
import vista.VentanaJuego;

public class TurboRacer {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaJuego().setVisible(true);
        });
    }
}