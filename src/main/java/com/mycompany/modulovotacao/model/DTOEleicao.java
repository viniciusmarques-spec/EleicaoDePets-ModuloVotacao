/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;
import java.util.Date;
import java.time.*;
/**
 *
 * @author vinicius
 */
public class DTOEleicao {
    private int idEleicao;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private String situacao;

    public DTOEleicao(int idEleicao, LocalDateTime dataInicio, LocalDateTime dataFim, String situacao) {
        this.idEleicao = idEleicao;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.situacao = situacao;
    }



    public String verificarSituacao() {
        //boolean
        return situacao;
    }

    public boolean estaAberta() {
        LocalDateTime agora = LocalDateTime.now();
        return agora.isAfter(dataInicio) && agora.isBefore(dataFim);
    }

    public int getIdEleicao() {
        return idEleicao;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public LocalDateTime getDataFim() {
        return dataFim;
    }

    public String getSituacao() {
        return situacao;
    }
}
