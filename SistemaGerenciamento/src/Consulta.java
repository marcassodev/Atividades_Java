/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author T-GAMER
 */
public class Consulta {
    
   private boolean realizada;
    private String observacoes;

    // Construtor Padrão
    public Consulta() {
    }

    // Construtor com parâmetros
    public Consulta(boolean realizada, String observacoes) {
        this.realizada = realizada;
        this.observacoes = observacoes;
    }

    // Getters e Setters
    public boolean isRealizada() {
        return realizada;
    }

    public void setRealizada(boolean realizada) {
        this.realizada = realizada;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}