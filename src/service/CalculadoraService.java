/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import model.Ajuste;
/**
 *
 * @author karen
 */
public class CalculadoraService {
     public double calcular(double monto, Ajuste ajuste) {
        if (ajuste == null) throw new IllegalArgumentException("Debe seleccionar un ajuste.");
        return ajuste.aplicar(monto);
    }
}
