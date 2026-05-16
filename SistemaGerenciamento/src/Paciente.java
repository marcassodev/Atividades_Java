/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author T-GAMER
 */
public class Paciente {

 private String nome;
 private String CPF;
 private String telefone;
 private String data;
 private boolean pacienteExistente;
 private boolean consultaRealizada;
 private Consulta consulta;
 
 
 public Paciente(String nome) {
       this.nome = nome;
       this.consulta = new Consulta();
    }
 
 public Paciente() {
        this.pacienteExistente = false;
        this.consultaRealizada = false;
    }
 
 public Paciente(String nome, String CPF, String telefone, String data, boolean pacienteExistente) {
        this.nome = nome;
        this.CPF = CPF;
        this.telefone = telefone;
        this.data = data;
        this.pacienteExistente = pacienteExistente;
        this.consultaRealizada = false;
        this.consulta = new Consulta();
    }

    public void setPacienteExistente(boolean pacienteExistente) {
        this.pacienteExistente = pacienteExistente;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

     public Consulta getConsulta() {
        return consulta;
    }

    public void setConsulta(Consulta consulta) {
        this.consulta = consulta;
    }
    
    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
 
    public boolean isPacienteExistente(){ 
        return pacienteExistente; 
    }
    
    public boolean isConsultaRealizada() { 
        return consultaRealizada; 
    }
    
    public void setConsultaRealizada(boolean consultaRealizada) { 
        this.consultaRealizada = consultaRealizada; 
    }
}
