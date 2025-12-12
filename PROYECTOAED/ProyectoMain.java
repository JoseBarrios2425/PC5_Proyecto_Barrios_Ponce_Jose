/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROYECTOAED;

/**
 *
 * @author BRANDO
 */
public class ProyectoMain {
    public static void main(String[] args){
       MapaCiudad mapa = new MapaCiudad();
       
       VentanaSeleccionOrigen v = new VentanaSeleccionOrigen(mapa);
       v.setVisible(true);
    }
}
