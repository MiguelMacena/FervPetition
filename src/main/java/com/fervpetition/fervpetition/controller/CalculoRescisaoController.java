package com.fervpetition.fervpetition.controller;

import com.fervpetition.fervpetition.dto.DadosContratoDTO;
import com.fervpetition.fervpetition.dto.ResultadoCalculoDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/calculos/rescisao")
public class CalculoRescisaoController {

    @PostMapping
    public ResponseEntity <ResultadoCalculoDTO> calcularRecisao(
        @RequestBody @Valid DadosContratoDTO dados
    ) {
        // Mock 

        ResultadoCalculoDTO resultado = new ResultadoCalculoDTO();
        return ResponseEntity.ok(resultado);

    }

}
