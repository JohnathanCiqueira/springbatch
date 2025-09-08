package com.desafiopagamentos.mapper;

import com.desafiopagamentos.model.Pagamento;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.validation.BindException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class PagamentoMapper  implements FieldSetMapper<Pagamento> {

    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/yy");

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public Pagamento mapFieldSet(FieldSet fieldSet) throws BindException {
        Pagamento pagamento = new Pagamento();
        pagamento.setNome(fieldSet.readString("nome"));
        pagamento.setCpf(fieldSet.readString("cpf"));
        pagamento.setAgencia(fieldSet.readInt("agencia"));
        pagamento.setConta(fieldSet.readString("conta"));
        pagamento.setValor(fieldSet.readBigDecimal("valor"));
        // Lê o campo "mesReferencia" no formato MM/yy
        YearMonth ym = YearMonth.parse(fieldSet.readString("mesReferencia"), dateFormatter);
        pagamento.setMesReferencia(ym.atDay(1)); // transforma em LocalDate no dia 1 do mês
        pagamento.setHoraImportacao(LocalDateTime.now());
        return pagamento;

    }
}
