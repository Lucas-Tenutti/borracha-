package com.sgp.modelo;

public class borracha{
     
    #caracteristica
     private String nome; //atributo privado tipo string
     private String material;  //atributo privado tipo string
     privado String cor;  //atributo privado tipo string

    //construtor
    public borracha(String nome, String material, String cor  ){
        this.nome = nome;
        this.material = "";
        this.cor = "";
    }

    //construtor padrao
    public pessoa(){
        this.nome = "borracha";
        this.material = "látex";
        this.cor = "vermelha";
    }
}