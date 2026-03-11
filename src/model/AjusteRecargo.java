/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author karen
 */
public class AjusteRecargo extends Ajuste {
    @Override
    public String nombre() { return "Recargo 5%"; }

    @Override
    public double aplicar(double monto) { return monto * 1.05; }
}
