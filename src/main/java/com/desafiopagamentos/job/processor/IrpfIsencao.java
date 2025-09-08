package com.desafiopagamentos.job.processor;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class IrpfIsencao implements IrpfStrategy  {

    @Override
    public boolean isApplicable(BigDecimal valor) {
        return valor.compareTo(new BigDecimal("2259.21")) < 0;
    }

    @Override
    public BigDecimal calcularIrpf(BigDecimal valor, BigDecimal aliquota, BigDecimal parcelaDeduzir) {
        return BigDecimal.ZERO;
    }
}
