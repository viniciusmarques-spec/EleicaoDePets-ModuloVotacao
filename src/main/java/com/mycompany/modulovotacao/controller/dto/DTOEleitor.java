/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dto;

import com.mycompany.modulovotacao.model.Eleitor;

/**
 *
 * @author vinicius
 */
public class DTOEleitor {
    public final int idEleitor;
    public final String nome;
    public final String matricula;

    public DTOEleitor(Eleitor eleitor) {
        this.idEleitor = eleitor.getIdEleitor();
        this.nome = "";
        this.matricula = eleitor.getMatricula();
    }
}
