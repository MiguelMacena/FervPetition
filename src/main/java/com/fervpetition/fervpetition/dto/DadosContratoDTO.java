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
    private Integer cargaHorariaMensal;


    private String jornadaTrabalho;


    private String escalaTrabalho;


 /// Métodos Getter e Setters   

    public LocalDate getDataAdmissão(){
        return dataAdmissao;
    }

    public void setDataAdmissão(LocalDate dataAdmissao){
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
        return cargaHorariaMensal;
    }

    public void setCargaHorarioMensal(Integer cargaHorarioMensal){
        this.cargaHorariaMensal = cargaHorarioMensal;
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
