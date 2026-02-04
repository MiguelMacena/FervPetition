package com.fervpetition.fervpetition.service;

import com.fervpetition.fervpetition.dto.DadosContratoDTO;
import com.fervpetition.fervpetition.dto.ResultadoCalculoDTO;

public interface CalculoRescisaoStrategy {

/// Define um contrato para calcular o Pedido - uso de Strategy Pattern

    ResultadoCalculoDTO calcular (DadosContratoDTO dados);
}
