package com.fervpetition.fervpetition.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;


public class DadosContratoDTO {

    @NotNull
    private LocalDate dataAdmissao;

    @NotNull
    private LocalDate dataDispensa;

    @NotNull
    @Positive
    private BigDecimal salario;

    @NotNull
    private Integer cargaHorarioMensal;


    private String jornadaTrabalho;


    private String escalaTrabalho;


 /// Métodos Getters e Setters   

    public LocalDate getDataAdmissao(){
        return dataAdmissao;
    }

    public void setDataAdmissao(LocalDate dataAdmissao){
        this.dataAdmissao = dataAdmissao;

    }
    
    public LocalDate getDataDispensa(){
        return dataDispensa;
    }

    public void setDataDispensa(LocalDate dataDispensa){
        this.dataDispensa = dataDispensa;
    }

    public BigDecimal getSalario(){
        return salario;
    }

    public void setSalario(BigDecimal salario){
        this.salario = salario;
    }

    public Integer getCargaHorarioMensal(){
        return cargaHorarioMensal;
    }

    public void setCargaHorarioMensal(Integer cargaHorarioMensal){
        this.cargaHorarioMensal = cargaHorarioMensal;
    }

    public String getJornadaTrabalho(){
        return jornadaTrabalho;
    }

    public void setJornadaTrabalho(String jornadaTrabalho){
        this.jornadaTrabalho = jornadaTrabalho;
    }

    public String getEscalaTrabalho(){
        return escalaTrabalho;
    }

    public void setEscalaTrabalho(String escalaTrabalho){
        this.escalaTrabalho = escalaTrabalho;
    }

}
