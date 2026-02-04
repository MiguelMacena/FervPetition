package com.fervpetition.fervpetition.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;

import org.springframework.stereotype.Component;

import com.fervpetition.fervpetition.dto.DadosContratoDTO;
import com.fervpetition.fervpetition.dto.ResultadoCalculoDTO;



@Component
public class DispensaSemJustaCausaStrategy {

    @Override
    public ResultadoCalculoDTO calcular(DadosContratoDTO dados) {

        ResultadoCalculoDTO resultado = new ResultadoCalculoDTO();

        BigDecimal avisoPrevio = calcularAvisoPrevio(dados);
        BigDecimal saldoSalario = calcularSaldoSalario(dados);
        BigDecimal decimoTerceiro = calcularDecimoTerceiro(dados);
        BigDecimal feriasProporcionais = calcularFeriasProporcionais(dados);
        BigDecimal umTercoFeriasProporcionais = feriasProporcionais.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        BigDecimal feriasVencidas = calcularFeriasVencidas(dados);
        BigDecimal umTercoFeriasVencidas = feriasVencidas.divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        BigDecimal total = avisoPrevio
                .add(saldoSalario)
                .add(decimoTerceiro)
                .add(feriasProporcionais)
                .add(umTercoFeriasProporcionais)
                .add(feriasVencidas)
                .add(umTercoFeriasVencidas);

        resultado.setAvisoPrevio(avisoPrevio);
        resultado.setSaldoSalario(saldoSalario);
        resultado.setDecimoTerceiro(decimoTerceiro);
        resultado.setFeriasProprocionais(feriasProporcionais);
        resultado.setUmTercoFeriasProporcionais(umTercoFeriasProporcionais);
        resultado.setFeriasVencidas(feriasVencidas);
        resultado.setUmTercoFeriasVenciadas(umTercoFeriasVencidas);
        resultado.setTotalVerbas(total);

        return resultado;
    }

    private BigDecimal calcularAvisoPrevio(DadosContratoDTO dados) {
        return dados.getSalario();
    }

    private BigDecimal calcularSaldoSalario( DadosContratoDTO dados) {

        /// Conta quantos dias existem entre as datas

        long diasTrabalhados = ChronoUnit.DAYS.between(
            dados.getDataDispensa().withDayOfMonth(1),
            dados.getDataDispensa()
        ) + 1;

        /// Calcula valor dos dias com base no salário geral

        BigDecimal valorDia = dados.getSalario()
                .divide(BigDecimal.valueOf(30), 2 , RoundingMode.HALF_UP);


        /// Retorna valor do dia x dias trabalhados

        return valorDia.multiply(BigDecimal.valueOf(diasTrabalhados));

    }


    private BigDecimal calcularDecimoTerceiro (DadosContratoDTO dados) {

        /// Conta meses entre as datas de Admissão e Dispensa

        long mesesTrabalhados = ChronoUnit.MONTHS.between(
            dados.getDataAdmissao().withDayOfMonth(1),
            dados.getDataDispensa().withDayOfMonth(1)
        );

        /// Calcula o valor do Mês com base no salário

        BigDecimal valorMes = dados.getSalario()
                .divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);

        /// Retorna o valor mensal do 13° x mêsês trabalhados
            
        return valorMes.multiply(BigDecimal.valueOf(mesesTrabalhados));

        ///  Possivel feat - pela legislação, um mês só conta para 13º se o funcionário tiver trabalhado 15 dias ou mais naquele mês.
    }

    private BigDecimal calcularFeriasProporcionais( DadosContratoDTO dados) {

        /// Conta meses entre datas de Admissão e Dispensa

        long meses = ChronoUnit.MONTHS.between(
            dados.getDataAdmissao(),
            dados.getDataDispensa()
        );

        /// Calcula o valor do Mês com base no salário

        BigDecimal valorMes = dados.getSalario()
                .divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);

        return valorMes.multiply(BigDecimal.valueOf(meses));

        ///  Possivel feat - 15 dias mínimos por mês, casos em que o funcionário sai no mesmo mês que entrou
    }

    private BigDecimal calcularFeriasVencidas(DadosContratoDTO dados) {

        /// Conta quantidades de Anos entre a data de Admissão e Dispensa

        long anos = ChronoUnit.YEARS.between(
            dados.getDataAdmissao(),
            dados.getDataDispensa()
        );

        /// Retorna salario caso o seja maior que 1

        return anos > 0 ? dados.getSalario() : BigDecimal.ZERO;

        ///  Possivel feat - Cada ano completo gera 1 período de férias vencidas, 1/3 constitucional 
    }
}
