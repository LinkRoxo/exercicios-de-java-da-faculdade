package com.mackenzie.triangulo;

/**
 *
 * @author Filipe Franchini Ferreira Fontes
 */
public class Triangulo {
    int x, y, z;
    String tipo;
    
    
    public Triangulo(int x, int y, int z){
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public boolean ehTriangulo(){
        return (x < y + z) && (y < x + z) && (z < x + y);
    }
    
    public boolean ehEquilatero() {
        return x == y && x == z;
    }
    
    public boolean ehIsoseles() {
        return x == y && x != z;    
    }
    
    public boolean ehEscaleno() {
        if (this.ehTriangulo()) {
            return x != y && x != z;
        } else {
            return false;
        }
    }
}