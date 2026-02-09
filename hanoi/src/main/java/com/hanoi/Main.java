package com.hanoi;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
public static Scanner sc = new Scanner (System.in);
    public static void main(String[] args) {
         ArrayList<Integer> torreA = new ArrayList<>() ;
        ArrayList<Integer> torreB = new ArrayList<>() ;
        ArrayList<Integer> torreC = new ArrayList<>() ;
        Validaciones juegoHanoi = new Validaciones(torreA, torreB, torreC, 0);
        do { 

            char origen = sc.next().charAt(0);
            char destino = sc.next().charAt(0);
            System.out.println("quieres salir del juego");
            String opcionSalida = sc.nextLine();
            opcionSalida = toLowerCase(opcionSalida);
            seguirJuego(opcionSalida);
        } while ();
        
    }
}