/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

/**
 *
 * @author vinicius
 */
public class Candidato {
    private int idCandidato;
    private String nomePet;
    private String raca;
    private String genero;
    private String descricao;
    private Imagem fotografia;

    public Candidato(int idCandidato, String nomePet, String raca, String genero, String descricao, Imagem fotografia) {
        this.idCandidato = idCandidato;
        this.nomePet = nomePet;
        this.raca = raca;
        this.genero = genero;
        this.descricao = descricao;
        this.fotografia = fotografia;
    }

    public int getIdCandidato() {
        return idCandidato;
    }

    public String getNomePet() {
        return nomePet;
    }

    public String getRaca() {
        return raca;
    }

    public String getGenero() {
        return genero;
    }

    public String getDescricao() {
        return descricao;
    }

    public Imagem getFotografia() {
        return fotografia;
    }



    
    
}
