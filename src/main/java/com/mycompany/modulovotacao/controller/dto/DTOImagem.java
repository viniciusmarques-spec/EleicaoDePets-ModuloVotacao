/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dto;

import com.mycompany.modulovotacao.model.Imagem;

/**
 *
 * @author vinicius
 */
public class DTOImagem {
    public Object dados;

    public DTOImagem(Imagem imagem) {
        this.dados = (Object) imagem.getData();
    }
    
}
