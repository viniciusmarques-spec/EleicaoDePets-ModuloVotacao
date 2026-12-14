/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

/**
 *
 * @author vinicius
 */
public class DTOCandidato {
    private int idCandidato;
    private String nomePet;
    private String nomeResponsavel;
    private String fotografia;
    private boolean ativo;

    public DTOCandidato(int idCandidato, String nomePet, String nomeResponsavel, String fotografia, boolean ativo) {
        this.idCandidato = idCandidato;
        this.nomePet = nomePet;
        this.nomeResponsavel = nomeResponsavel;
        this.fotografia = fotografia;
        this.ativo = ativo;
    }
    
    public void consultarDisponibilidade() {
        //boolean
        return;
    }

    public int getIdCandidato() {
        return idCandidato;
    }

    public String getNomePet() {
        return nomePet;
    }

    public String getNomeResponsavel() {
        return nomeResponsavel;
    }

    public String getFotografia() {
        return fotografia;
    }

    public boolean isAtivo() {
        return ativo;
    }
}
