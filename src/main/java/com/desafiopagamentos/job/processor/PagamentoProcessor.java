package com.desafiopagamentos.job.processor;

import com.desafiopagamentos.repository.ImpostosRepository;
import com.desafiopagamentos.model.Impostos;
import com.desafiopagamentos.model.Pagamento;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Configuration
public abstract class PagamentoProcessor  implements ItemProcessor<Pagamento, Pagamento> {

    private final ImpostosRepository impostosRepository;

    public PagamentoProcessor(ImpostosRepository impostosRepository) {
        this.impostosRepository = impostosRepository;
    }


    @Override
    public Pagamento process(Pagamento item) throws Exception {

        List<Impostos> listImpostos = impostosRepository.findAll();

        BigDecimal  aliquota  = BigDecimal.ZERO;
        BigDecimal parcelaDeduzir = BigDecimal.ZERO;

        if (item.getValor().compareTo(new BigDecimal("2259.21")) < 0){
           IrpfIsencao irpfIsencao = new IrpfIsencao();
           irpfIsencao.calcularIrpf(item.getValor(), aliquota, parcelaDeduzir);

        }

        if (item.getValor().compareTo(new BigDecimal("2259.20")) > 0
                && item.getValor().compareTo(new BigDecimal("2826.66")) < 0) {
            for(Impostos impostos : listImpostos){
                if (impostos.getTipoTaxa() == 1){
                    aliquota = impostos.getAliquota();
                    parcelaDeduzir = impostos.getParcelaDeduzir();
                }
            }
            item.setIrpf((item.getValor().multiply(aliquota.divide(new BigDecimal(100), 4, RoundingMode.HALF_UP).subtract(parcelaDeduzir))));
        }

        if (item.getValor().compareTo(new BigDecimal("2826.65")) > 0
                && item.getValor().compareTo(new BigDecimal("3751.06")) < 0) {
            for(Impostos impostos : listImpostos){
                if (impostos.getTipoTaxa() == 2){
                    aliquota = impostos.getAliquota();
                    parcelaDeduzir = impostos.getParcelaDeduzir();
                }
            }
            item.setIrpf((item.getValor().multiply(aliquota.divide(new BigDecimal(100), 4, RoundingMode.HALF_UP).subtract(parcelaDeduzir))));
        }

        if (item.getValor().compareTo(new BigDecimal("3751.05")) > 0
                && item.getValor().compareTo(new BigDecimal("4664.69")) < 0) {
            for(Impostos impostos : listImpostos){
                if (impostos.getTipoTaxa() == 3){
                    aliquota = impostos.getAliquota();
                    parcelaDeduzir = impostos.getParcelaDeduzir();
                }
            }
            item.setIrpf((item.getValor().multiply(aliquota.divide(new BigDecimal(100), 4, RoundingMode.HALF_UP).subtract(parcelaDeduzir))));
        }

        if (item.getValor().compareTo(new BigDecimal("4664.67")) > 0 ) {
            for(Impostos impostos : listImpostos){
                if (impostos.getTipoTaxa() == 4){
                    aliquota = impostos.getAliquota();
                    parcelaDeduzir = impostos.getParcelaDeduzir();
                }
            }
            item.setIrpf((item.getValor().multiply(aliquota.divide(new BigDecimal(100), 4, RoundingMode.HALF_UP).subtract(parcelaDeduzir))));
        }



        return item;
    }

}