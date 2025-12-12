/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PROYECTOAED;

/**
 *
 * @author BRANDO
 */
public class Lugar implements Comparable<Lugar>{
    private String nombre;
    private TipoLugar tipo;
    private int x,y;

    //Constructor
    public Lugar(String nombre, TipoLugar tipo, int x, int y) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.x = x;
        this.y = y;
    }

    //Getters
    public String getNombre() {
        return nombre;
    }

    public TipoLugar getTipo() {
        return tipo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public int compareTo(Lugar o) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
    @Override
    public String toString() {
        return  nombre + " tipo=" + tipo;
    }
    @Override
public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Lugar)) return false;
    Lugar otro = (Lugar) o;
    return x == otro.x &&
           y == otro.y &&
           nombre.equals(otro.nombre) &&
           tipo == otro.tipo;
}



}
