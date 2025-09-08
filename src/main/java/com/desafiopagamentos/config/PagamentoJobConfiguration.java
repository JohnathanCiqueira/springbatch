package com.desafiopagamentos.config;

import com.desafiopagamentos.job.tasklet.PagamentoMoverArquivos;
import com.desafiopagamentos.model.Pagamento;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class PagamentoJobConfiguration {

    @Autowired
    private PlatformTransactionManager transactionManager;

    @Autowired
    private PagamentoMoverArquivos pagamentoMoverArquivos;

    @Bean
    public Job job(Step passoInicial, JobRepository jobRepository) {
        return new JobBuilder("geracao-tickets", jobRepository)
                .start(passoInicial)
                .next(pagamentoMoverArquivos.moverArquivosStep(jobRepository, transactionManager)) // move o arquivo depois que executado
                .incrementer(new RunIdIncrementer()) // rastreabilidade
                .build();
    }

    @Bean
    public Step passoInicial(ItemReader<Pagamento> reader, ItemWriter<Pagamento> writer, ItemProcessor<Pagamento, Pagamento> processor, JobRepository jobRepository) {
        return new StepBuilder("passo-inicial", jobRepository)
                .<Pagamento, Pagamento>chunk(100, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .allowStartIfComplete(true) // ✅ força rodar mesmo já tendo sido completado
                .build();
    }

}
