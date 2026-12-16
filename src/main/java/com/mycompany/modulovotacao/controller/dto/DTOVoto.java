/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dto;

import com.mycompany.modulovotacao.model.Voto;
import java.time.LocalDateTime;

/**
 *
 * @author vinicius
 */
public class DTOVoto {
    public final int idVoto;
    public final LocalDateTime dataHora;

    public DTOVoto(Voto voto) {
        this.idVoto = voto.getIdVoto();
        this.dataHora = voto.getDataHora();
    }

}
