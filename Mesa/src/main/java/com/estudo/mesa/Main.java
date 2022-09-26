/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.estudo.mesa;

/**
 *
 * @author filip
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        Mesa m = new Mesa(10, 10, 10, "Madeira", 4);
        Mesa m2 = new Mesa(20, 20, 20, "Metal", 10);
        System.out.println(m.tamanho_mesa());
        System.out.println(m2.tamanho_mesa());
        
        System.out.println(m.material());
        System.out.println(m2.material());
    }
}
