/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 */
public class FuncionDeCalculo {

    public FuncionDeCalculo() {
    }

    public long metodoCandido(long num) {
        int uno = -1;
        int resultado = 0;
        for (int i = 1; i <= num; i++) {
            resultado += uno * i;
            uno *= -1;
        }
        return resultado;
    }

    public long metodoOptimo(long num) {
        long resultado;
        
        if (num % 2 == 0) {
            resultado = num / 2;
        } else {
            resultado = ((num + 1) / 2) * -1;
        }
        return resultado;
    }
}
