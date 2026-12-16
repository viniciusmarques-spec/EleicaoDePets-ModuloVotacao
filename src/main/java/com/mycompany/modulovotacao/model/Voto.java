/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

import java.time.LocalDateTime;

/**
 *
 * @author vinicius
 */
public class Voto {
    private int idVoto;
    private int idCandidato;
    private int idEleitor;
    private int idEleicao;
    private LocalDateTime dataHora;

    public Voto(int idVoto, int idCandidato, int idEleitor, int idEleicao, LocalDateTime dataHora) {
        this.idVoto = idVoto;
        this.idCandidato = idCandidato;
        this.idEleitor = idEleitor;
        this.idEleicao = idEleicao;
        this.dataHora = dataHora;
    }

    public Voto(int idCandidato, int idEleitor, int idEleicao, LocalDateTime dataHora) {
        this.idVoto = 0;
        this.idCandidato = idCandidato;
        this.idEleitor = idEleitor;
        this.idEleicao = idEleicao;
        this.dataHora = dataHora;
    }

    public int getIdVoto() {
        return idVoto;
    }

    public int getIdCandidato() {
        return idCandidato;
    }

    public int getIdEleitor() {
        return idEleitor;
    }

    public int getIdEleicao() {
        return idEleicao;
    }
    
    public LocalDateTime getDataHora() {
        return dataHora;
    }
    
}
