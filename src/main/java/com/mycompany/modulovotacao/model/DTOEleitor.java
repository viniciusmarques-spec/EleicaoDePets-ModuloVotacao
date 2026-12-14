/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

/**
 *
 * @author vinicius
 */
public class DTOEleitor {
    private int idEleitor;
    private String matricula;
    private String senha;
    private boolean jaVotou;

    public DTOEleitor(int idEleitor, String matricula, String senha, boolean jaVotou) {
        this.idEleitor = idEleitor;
        this.matricula = matricula;
        this.senha = senha;
        this.jaVotou = jaVotou;
    }
    
    public boolean validarCredenciais() {
        //boolean
        return jaVotou;
    }

    public void consultarSituacaoVoto() {
        //boolean
        return;
    }

    public int getIdEleitor() {
        return idEleitor;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isJaVotou() {
        return jaVotou;
    }
    
}
