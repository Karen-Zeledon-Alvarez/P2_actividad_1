/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author karen
 */
public abstract class Ajuste {
    public abstract String nombre();
    public abstract double aplicar(double monto);
    @Override
    public String toString(){
        return nombre();
    }
}
