package com.desafiopagamentos.job.writer;

import com.desafiopagamentos.model.Pagamento;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class PagamentoWriter {

    @Bean
    public ItemWriter<Pagamento> writer(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Pagamento>()
                .dataSource(dataSource)
                .sql(
                        "INSERT INTO pagamento (nome, cpf, agencia, conta, valor, irpf, mes_referencia, hora_importacao) VALUES" +
                                " (:nome, :cpf, :agencia, :conta, :valor, :irpf, :mesReferencia, :horaImportacao)"
                )
                .itemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>())
                .build();
    }
}
