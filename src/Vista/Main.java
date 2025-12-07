/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import Modelo.FuncionDeCalculo;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.time.StopWatch;
/**
 *
 */
public class Main {

    public static void main(String[] args) {
        FuncionDeCalculo f = new FuncionDeCalculo();
        StopWatch tiempo = new StopWatch();
        long num = 4;

        System.out.print("INSTANCIA 1:\n");
        System.out.println( "NUMERO: 4 \n");

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.start();
        System.out.println(f.metodoCandido(num));
        tiempo.stop();
        long mili = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili + " microsegundos \n");
        
        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(f.metodoOptimo(num));
        tiempo.stop();
        long mili2 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili2 + " microsegundos");
        
        tiempo.reset();
        System.out.print("INSTANCIA 2:\n");
        System.out.println( "NUMERO: 5 \n");
        long num2 = 5;
        
        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.start();
        System.out.println(f.metodoCandido(num2));
        tiempo.stop();
        long mili3 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili3 + " microsegundos \n");
        
        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(f.metodoOptimo(num2));
        tiempo.stop();
        long mili4 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili4 + " microsegundos");
        
        tiempo.reset();
        System.out.print("INSTANCIA 3:\n");
        System.out.println( "NUMERO: 78975324699 \n");
        long num3 = 100000017040846l;

        System.out.print("RESULTADO METODO CANDIDO: ");
        tiempo.start();
        //System.out.println(f.metodoCandido(num3));
        tiempo.stop();
        long mili5 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili5 + " microsegundos \n");
        System.out.print( "RESULTADO METODO OPTIMO: ");
        tiempo.reset();
        tiempo.start();
        System.out.println(f.metodoOptimo(num3));
        tiempo.stop();
        long mili6 = tiempo.getTime(TimeUnit.MICROSECONDS);
        System.out.println("Tiempo del proceso:" + mili6 + " microsegundos");
    }
}
