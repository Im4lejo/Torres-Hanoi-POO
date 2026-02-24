package com.hanoi;
import java.util.ArrayList;
import java.util.Arrays;
public class Validaciones {
    ArrayList<Integer> torreA = new ArrayList<>() ;
 ArrayList<Integer> torreB = new ArrayList<>() ;
    ArrayList<Integer> torreC = new ArrayList<>() ;
    // Constructor
    public Validaciones (int cantidadDiscos){
        
        torreA = new ArrayList<>();
        torreB = new ArrayList<>();
        torreC = new ArrayList<>();
        // crear los discos automaticamente, cada vez que se inicia un nuevo juego
        for (int i = cantidadDiscos; i >= 1; i--) {
            torreA.add(i);
        }
    }

    public ArrayList<Integer> torreOrigen (char elegirTorreOrigen){
        
        return switch (elegirTorreOrigen) {
            case 'a' -> this.torreA;
            case 'b' -> this.torreB;
            case 'c' -> this.torreC;
            default -> null;
        };
 
    }

    public ArrayList<Integer> torreDestino (char elegirTorreDestino){     
        
        return switch (elegirTorreDestino) {
            case 'a' -> this.torreA;
            case 'b' -> this.torreB;
            case 'c' -> this.torreC;
            default -> null;
        };

    }

    public  boolean validoDiferenciaTorres(ArrayList<Integer> torreOrigen, ArrayList<Integer> torreDestino){
        return !torreOrigen.equals(torreDestino);
       
    }

    public boolean validoOrigenVacio(ArrayList<Integer> torreOrigen){      
        return !torreOrigen.isEmpty();
    }

    public boolean validoDestinoVacio(ArrayList<Integer> torreDestino){
        return torreDestino.isEmpty(); 
    }
    public boolean validoCompararOrigenDestino(ArrayList<Integer> torreOrigen, ArrayList<Integer> torreDestino){
        return torreOrigen.get(torreOrigen.size()-1)< torreDestino.get(torreDestino.size()-1) ;
    }
    public void moverDisco (ArrayList<Integer> torreOrigen, ArrayList<Integer> torreDestino){
        int temporal  = torreOrigen.remove(torreOrigen.size()-1);
        torreDestino.add(temporal);
    }               

    public static boolean seguirJuego (String opcionSalida){
            return opcionSalida.equals("si");
    }
    public void mostrarTorres() {
        System.out.println("A -> " + torreA);
        System.out.println("B -> " + torreB);
        System.out.println("C -> " + torreC);
        System.out.println();
    }   
    public boolean seguirJuegoTerminado() {
        return torreB.equals(Arrays.asList(3, 2, 1)) || torreC.equals(Arrays.asList(3, 2, 1));
    }
}
