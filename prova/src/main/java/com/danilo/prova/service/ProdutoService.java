package com.danilo.prova.service;

import com.danilo.prova.model.ProdutoModel;
import com.danilo.prova.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    //Inicializador sem utilizar o construtor
    @Autowired
    private ProdutoRepository produtoRepository;

    //Listar todos
    public List<ProdutoModel> findAll() {
        return produtoRepository.findAll();
    }

    //Buscar por id
    public ProdutoModel findById(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    //Salvar produtos
    public ProdutoModel salvar(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    //Atualizar produtos
    public ProdutoModel atualizar(ProdutoModel produtoModel, Long id) {

        ProdutoModel produtoSalvo = produtoRepository.findById(id).orElse(null);
        produtoSalvo.setNome(produtoModel.getNome());
        produtoSalvo.setDescricao(produtoModel.getDescricao());

        return produtoRepository.save(produtoSalvo);
    }

    //Deletar produtos
    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }
}


