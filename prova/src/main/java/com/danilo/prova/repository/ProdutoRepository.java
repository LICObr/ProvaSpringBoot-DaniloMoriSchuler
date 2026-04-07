package com.danilo.prova.repository;

import com.danilo.prova.model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Repositório
@Repository
public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}
