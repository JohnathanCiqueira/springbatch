package com.desafiopagamentos.job.reader;

import com.desafiopagamentos.mapper.PagamentoMapper;
import com.desafiopagamentos.model.Pagamento;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class PagamentoReader {

    @Bean
    public ItemReader<Pagamento> reader() {
        return new FlatFileItemReaderBuilder<Pagamento>()
                .name("leitura-csv")
                .resource(new FileSystemResource("files/dados_ficticios.csv"))
                .comments("--")
                .delimited()
                .delimiter("|")
                .names("nome", "cpf", "agencia", "conta", "valor", "mesReferencia")
                .fieldSetMapper(new PagamentoMapper())
                .linesToSkip(1)
                .strict(false) // 🔴 não dá erro se o arquivo não existir
                .build();

    }
}
