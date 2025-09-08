package com.desafiopagamentos.repository;

import com.desafiopagamentos.model.Impostos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImpostosRepository extends JpaRepository<Impostos,Long> {
}
