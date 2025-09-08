package com.desafiopagamentos.job.processor;

import com.desafiopagamentos.model.Impostos;
import com.desafiopagamentos.model.Pagamento;
import com.desafiopagamentos.repository.ImpostosRepository;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Configuration
public abstract class PagamentoProcessorNew implements ItemProcessor<Pagamento, Pagamento> {

    private final ImpostosRepository impostosRepository;

    private final List<IrpfStrategy> strategies;

    public PagamentoProcessorNew(ImpostosRepository impostosRepository, List<IrpfStrategy> strategies) {
        this.impostosRepository = impostosRepository;
        this.strategies = strategies;
    }

    @Override
    public Pagamento process(Pagamento item) throws Exception {
        List<Impostos> listImpostos = impostosRepository.findAll();

        strategies.stream()
                .filter(s -> s.isApplicable(item.getValor()))
                .findFirst()
                .ifPresent(strategy -> {
                    if (strategy instanceof IrpfIsencao) {
                        item.setIrpf(BigDecimal.ZERO);
                    } else {
                        listImpostos.forEach(impostos ->
                                item.setIrpf(strategy.calcularIrpf(
                                        item.getValor(),
                                        impostos.getAliquota(),
                                        impostos.getParcelaDeduzir()
                                ))
                        );
                    }
                });

        return item;

    }





































}