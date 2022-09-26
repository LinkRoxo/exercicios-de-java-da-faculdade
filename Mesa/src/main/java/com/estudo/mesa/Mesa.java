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
public class Mesa {
    int altura;
    int largura;
    int comprimento;
    String material;
    int qtd_pes;
    
    
    public Mesa(int a, int l, int c, String m, int qtd_pes){
        this.altura = a;
        this.largura = l;
        this.comprimento = c;
        
        this.material = m;
        this.qtd_pes = qtd_pes;
    }
    
    public String tamanho_mesa(){
        String tamanho;
        tamanho = "Altura: " + this.altura + " Largura: " + this.largura + " Comprimento: " + this.comprimento;
        
        return tamanho;
    }
    
    public String material(){
        return this.material;
    }
    
}
