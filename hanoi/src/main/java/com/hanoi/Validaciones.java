package com.hanoi;
import java.util.ArrayList;
public class Validaciones {
    private char elegirTorreOrigen;
    private char elegirTorreDestino;
    ArrayList<Integer> torreA = new ArrayList<>() ;
    ArrayList<Integer> torreB = new ArrayList<>() ;
    ArrayList<Integer> torreC = new ArrayList<>() ;
    // Constructor
    public Validaciones ( ArrayList<Integer> torreA, ArrayList<Integer> torreB, ArrayList<Integer> torreC, int cantidadDiscos ){
        
        torreA = new ArrayList<>();
        torreB = new ArrayList<>();
        torreC = new ArrayList<>();
        // crear los discos automaticamente, cada vez que se inicia un nuevo juego
        for (int i = cantidadDiscos; i >= 1; i--) {
            torreA.add(i);
        }
    }

    public static ArrayList<Integer> torreOrigen (char elegirTorreOrigen, ArrayList<Integer> torreA, ArrayList<Integer> torreB ,ArrayList<Integer> torreC){
        
        return switch (elegirTorreOrigen) {
            case 'a' -> torreA;
            case 'b' -> torreB;
            case 'c' -> torreC;
            default -> throw new IllegalArgumentException("Torre inválida");
        };

    }

    public static ArrayList<Integer> torreDestino (char elegirTorreDestino, ArrayList<Integer> torreA, ArrayList<Integer> torreB ,ArrayList<Integer> torreC){
        
        return switch (elegirTorreDestino) {
            case 'a' -> torreA;
            case 'b' -> torreB;
            case 'c' -> torreC;
            default -> throw new IllegalArgumentException("Torre inválida");
        };

    }

    public boolean validoDiferenciaTorres(){
        ArrayList<Integer> opcOrigen = torreOrigen(elegirTorreOrigen,torreA,torreB,torreC);
        ArrayList<Integer> opcDestino = torreDestino(elegirTorreDestino,torreA,torreB,torreC);

        return !opcOrigen.equals(opcDestino);
       
    }

    public boolean validoOrigenVacio(){
       
        ArrayList<Integer> opcOrigen = torreOrigen(elegirTorreOrigen,torreA,torreB,torreC);

        return !opcOrigen.isEmpty();
    }

    public boolean validoDestinoVacio(){
       
        ArrayList<Integer> opcDestino = torreDestino(elegirTorreDestino,torreA,torreB,torreC);

        return opcDestino.isEmpty();
    }
    public boolean validoCompararOrigenDestino(){
        ArrayList<Integer> opcOrigen = torreOrigen(elegirTorreOrigen,torreA,torreB,torreC);
        ArrayList<Integer> opcDestino = torreDestino(elegirTorreDestino,torreA,torreB,torreC);

        return opcOrigen.get(opcOrigen.size()-1)< opcDestino.get(opcDestino.size()-1) ;
    }
    public void moverDisco (char elegirTorreOrigen ,char elegirTorreDestino,  ArrayList<Integer> torreA, ArrayList<Integer> torreB ,ArrayList<Integer> torreC){
        ArrayList<Integer> torreOrigen = torreOrigen(elegirTorreOrigen,torreA,torreB,torreC);
        ArrayList<Integer> torreDestino = torreDestino(elegirTorreDestino,torreA,torreB,torreC);
        int temporal  = torreOrigen.remove(torreOrigen.size()-1);
        torreDestino.add(temporal);
    }

    public boolean seguirJuego (String opcionSalida){
            return opcionSalida.equals("salir");
            return !opcionSalida.equals("salir");
    }

}
