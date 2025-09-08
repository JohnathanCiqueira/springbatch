package com.desafiopagamentos.job.tasklet;

import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import java.io.File;

@Configuration
public class PagamentoMoverArquivos {

    @Bean
    public Tasklet moverArquivosTasklet() {
        return (contribution, chunkContext) -> {
            File pastaOrigem = new File("files");
            File pastaDestino = new File("imported-files");

            if(!pastaDestino.exists()){
                pastaDestino.mkdir();
            }

            File[] arquivos = pastaOrigem.listFiles((dir, name) ->  name.endsWith(".csv"));

            if(arquivos != null){
                for(File arquivo : arquivos){
                    File arquivoDestino = new File(pastaDestino, arquivo.getName());
                    if(arquivo.renameTo(arquivoDestino)){
                        System.out.println("Arquivo movido: " + arquivo.getName());
                    }else{
                        throw new RuntimeException("Não foi possível mover ao mover arquivo: " + arquivo.getName());
                    }
                }
            }
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Step moverArquivosStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("mover-arquivo", jobRepository)
                .tasklet(moverArquivosTasklet(), transactionManager)
                .allowStartIfComplete(true) // ✅ força rodar mesmo já tendo sido completado
                .build();
    }
}
