package com.desafiopagamentos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Impostos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal aliquota;
    private BigDecimal parcelaDeduzir;
    private Integer tipoTaxa;

    public Impostos(BigDecimal aliquota, BigDecimal parcelaDeduzir, Integer tipoTaxa) {
        this.aliquota = aliquota;
        this.parcelaDeduzir = parcelaDeduzir;
        this.tipoTaxa = tipoTaxa;
    }


}
