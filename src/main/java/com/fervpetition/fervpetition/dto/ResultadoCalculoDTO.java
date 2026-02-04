package com.fervpetition.fervpetition.dto;

import java.math.BigDecimal;

public class ResultadoCalculoDTO {

    private BigDecimal avisoPrevio;
    private BigDecimal saldoSalario;
    private BigDecimal decimoTerceiro;
    private BigDecimal feriasProprocionais;
    private BigDecimal umTercoFeriasProporcionais;
    private BigDecimal feriasVencidas;
    private BigDecimal umTercoFeriasVenciadas;
    private BigDecimal totalVerbas;

/// Métodos Getters e Setters

    public BigDecimal getAvisoPrevio(){
        return avisoPrevio;
    }

    public void setAvisoPrevio(BigDecimal avisoPrevio){
        this.avisoPrevio = avisoPrevio;
        
    }

    public BigDecimal getSaldoSalario(){
        return saldoSalario;
    }

    public void setSaldoSalario(BigDecimal saldoSalario){
        this.saldoSalario = saldoSalario;
        
    }

    public BigDecimal getDecimoTerceiro(){
        return  decimoTerceiro;
    }

    public void setDecimoTerceiro(BigDecimal decimoTerceiro){
        this.decimoTerceiro = decimoTerceiro;
        
    }

    public BigDecimal getFeriasProporcionais(){
        return feriasProprocionais;
    }

    public void setFeriasProprocionais(BigDecimal feriasProporcionais){
        this.feriasProprocionais = feriasProporcionais;
        
    }

    public BigDecimal getUmTercoFeriasProporcionais(){
        return umTercoFeriasProporcionais;
    }

    public void setUmTercoFeriasProporcionais(BigDecimal umTercoFeriasProporcionais){
        this.umTercoFeriasProporcionais = umTercoFeriasProporcionais;
        
    }

    public BigDecimal getFeriasVencidas(){
        return feriasVencidas;
    }

    public void setFeriasVencidas(BigDecimal feriasVencidas){
        this.feriasVencidas = feriasVencidas;
        
    }

    public BigDecimal getUmTercoFeriasVenciadas(){
        return umTercoFeriasVenciadas;
    }

    public void setUmTercoFeriasVenciadas(BigDecimal umTercoFeriasVenciadas){
        this.umTercoFeriasProporcionais = umTercoFeriasVenciadas;
        
    }

    public BigDecimal getTotalVerbas(){
        return totalVerbas;
    }

    public void setTotalVerbas(BigDecimal totalVerbas){
        this.totalVerbas = totalVerbas;
        
    }

}
