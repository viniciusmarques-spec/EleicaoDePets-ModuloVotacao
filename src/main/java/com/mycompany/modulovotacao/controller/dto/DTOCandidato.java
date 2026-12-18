/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dto;
import com.mycompany.modulovotacao.model.Candidato;

/**
 *
 * @author vinicius
 */
//
public class DTOCandidato {
    public final int idCandidato;
    public final String nomePet;
    public final String raca;
    public final String genero;
    public final String descricao;
    public final DTOImagem fotografia;

    public DTOCandidato(Candidato candidato) {
        this.idCandidato = candidato.getIdCandidato();
        this.nomePet = candidato.getNomePet();
        this.raca = candidato.getRaca();
        this.genero = candidato.getGenero();
        this.descricao = candidato.getDescricao();
        this.fotografia = new DTOImagem(candidato.getFotografia());
    }



}
