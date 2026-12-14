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
public class DTOVoto {
    private int idVoto;
    private LocalDateTime dataHora;

    public DTOVoto(int idVoto, LocalDateTime dataHora) {
        this.idVoto = idVoto;
        this.dataHora = dataHora;
    }
    
    public void registrar() {
        //boollean
        return;
    }

    public int getIdVoto() {
        return idVoto;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }
    
    
}
