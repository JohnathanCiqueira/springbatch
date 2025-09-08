package com.desafiopagamentos.component;

import com.desafiopagamentos.repository.ImpostosRepository;
import com.desafiopagamentos.model.Impostos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LogManager.getLogger(DataLoader.class);

    private final ImpostosRepository impostosRepository;

    public DataLoader(ImpostosRepository impostosRepository) {
        this.impostosRepository = impostosRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Este código roda assim que o programa inicia
        if (impostosRepository.count() == 0) {
            impostosRepository.save(new Impostos(BigDecimal.ZERO, BigDecimal.ZERO, 0));
            impostosRepository.save(new Impostos(new BigDecimal("7.5"), new BigDecimal("169.44"), 1));
            impostosRepository.save(new Impostos(new BigDecimal("15"), new BigDecimal("381.44"), 2));
            impostosRepository.save(new Impostos(new BigDecimal("22.5"), new BigDecimal("662.77"), 3));
            impostosRepository.save(new Impostos(new BigDecimal("27.5"), new BigDecimal("896.00"), 4));

            logger.info("Impostos iniciais inseridos no banco!");
            System.out.println("Impostos iniciais inseridos no banco!");

        }
    }
}