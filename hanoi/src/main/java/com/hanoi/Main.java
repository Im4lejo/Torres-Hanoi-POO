package com.hanoi;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static Scanner sc = new Scanner (System.in);
    public static void main(String[] args) {
        
        
        Validaciones juegoHanoi = new Validaciones(3);
        boolean salido = false;
        int cont = 0;
        do {    
            String opcionSalida;
            char origen = sc.next().charAt(0);
            System.out.println(origen);
            char destino = sc.next().charAt(0);
            System.out.println(destino);                                          
            ArrayList<Integer> torreO = juegoHanoi.torreOrigen(origen);
            ArrayList<Integer> torreD = juegoHanoi.torreDestino(destino);           
            boolean validarDiferenciaTorres = juegoHanoi.validoDiferenciaTorres(torreO, torreD);    
            if (torreO != null && torreD != null) {
                   if (validarDiferenciaTorres) {
                   boolean origenVacio = juegoHanoi.validoOrigenVacio(torreO);
                   if (origenVacio) {
                       boolean destinoVacio = juegoHanoi.validoDestinoVacio(torreD);
                       if (!destinoVacio) {
                            boolean compararDiscos = juegoHanoi.validoCompararOrigenDestino(torreO, torreD) ;
                            if (compararDiscos) {
                                juegoHanoi.moverDisco(torreO, torreD);
                            } else {
                                System.out.println("El disco del origen no puede ser mayor al disco del destino para sobreponer al destino");
                            }
                            
                       } else {
                                juegoHanoi.moverDisco(torreO, torreD);
                       }
                   } else {
                       System.out.println("La torre de origen no puede estar vacio");       
                   }
               } else {
                   System.out.println("Las torres no pueden ser iguales");
               }
               
            }else{
                System.out.println("Seleccion de torres inválidas");
            }
            cont++;  
                juegoHanoi.mostrarTorres();   
                boolean juegoTerminado = juegoHanoi.seguirJuegoTerminado();         
               if (juegoTerminado) {
                   System.out.println("quieres salir del juego");
                   //salida de juego START
                   opcionSalida = sc.nextLine();
                   opcionSalida = opcionSalida.toLowerCase();
                   salido = Validaciones.seguirJuego(opcionSalida);

               } else {
                   System.out.println("numeros de intentos: " + cont);
             
               }
            
            //salida de juego END
        } while (!salido);
        
    }
}