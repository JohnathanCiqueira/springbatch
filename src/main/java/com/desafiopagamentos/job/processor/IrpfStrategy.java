package com.desafiopagamentos.job.processor;

import java.math.BigDecimal;

public interface IrpfStrategy {
    boolean isApplicable(BigDecimal valor);
    BigDecimal calcularIrpf(BigDecimal valor, BigDecimal aliquota, BigDecimal parcelaDeduzir);
}