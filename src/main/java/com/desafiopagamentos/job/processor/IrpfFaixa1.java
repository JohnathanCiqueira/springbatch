package com.desafiopagamentos.job.processor;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class IrpfFaixa1 implements IrpfStrategy  {


    @Override
    public boolean isApplicable(BigDecimal valor) {
        return valor.compareTo(new BigDecimal("2259.20")) > 0 && valor.compareTo(new BigDecimal("2826.66")) < 0;
    }

    @Override
    public BigDecimal calcularIrpf(BigDecimal valor, BigDecimal aliquota, BigDecimal parcelaDeduzir) {
        return valor.multiply(aliquota.divide(new BigDecimal("100"), 4, RoundingMode.HALF_UP)).subtract(parcelaDeduzir);
    }
}
