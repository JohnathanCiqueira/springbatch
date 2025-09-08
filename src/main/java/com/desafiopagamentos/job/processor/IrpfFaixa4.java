package com.desafiopagamentos.job.processor;

import com.desafiopagamentos.model.Impostos;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class IrpfFaixa4 implements IrpfStrategy {

    @Override
    public boolean isApplicable(BigDecimal valor) {
        return valor.compareTo(new BigDecimal("4664.67")) > 0;
    }

    @Override
    public BigDecimal calcularIrpf(BigDecimal valor, BigDecimal aliquota, BigDecimal parcelaDeduzir) {
        return valor.multiply(aliquota.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)).subtract(parcelaDeduzir);
    }
}
