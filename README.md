# 📊 Aplicação Spring Batch - Processamento de Pagamentos com IRPF

## 📌 Descrição

Esta aplicação utiliza **Spring Batch** para processar arquivos **CSV** contendo informações de pagamentos.  
O fluxo principal consiste em:

1. **Leitura** de arquivos CSV contendo dados de pagamentos.
2. **Processamento** dos registros para cálculo do **Imposto de Renda (IRPF)** de acordo com as regras de 2025.
3. **Gravação** dos resultados no banco de dados, na tabela `pagamentos`.

---

## 📝 Estrutura da Tabela `pagamentos`

A tabela de destino (`pagamentos`) armazena os dados processados com a seguinte estrutura:

```java
Long id;
String nome;
String cpf;
Integer agencia;
String conta;
BigDecimal valor;
BigDecimal irpf;
LocalDate mesReferencia;
LocalDateTime horaImportacao;
