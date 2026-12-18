/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 *
 * @author vinicius
 */
public class Imagem {
    private String path;
    private byte[] dados;
    
    public Imagem(String path) {
        this.path = path;
    }

    public Imagem(Object o){
        if( o instanceof byte[]){
            this.dados = (byte[]) o;
        } else if( o instanceof String){
            this.path = (String) o;
        }
    }
    
    public Imagem(byte[] dados){
        this.dados = dados;
    }
    
    
    public Object getData(){
        if(path != null && !path.isBlank()){
            return path;
        }
        if(dados != null){
            return dados;
        }
        return null;
    }
    
}
