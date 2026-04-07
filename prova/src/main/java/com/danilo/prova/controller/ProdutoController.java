package com.danilo.prova.controller;

import com.danilo.prova.model.ProdutoModel;
import com.danilo.prova.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "produtos")
public class ProdutoController {

    //Inicializar sem o construtor
    @Autowired
    private ProdutoService produtoService;

    //buscar todos
    @GetMapping
    public List<ProdutoModel> findAll() {
        return  produtoService.findAll();
    }

    //buscar por id
    @GetMapping("{id}")
    public ProdutoModel findById(@PathVariable Long id) {
        return produtoService.findById(id);
    }

    //salvar novo produto
    @PostMapping
    public ProdutoModel salvar(@RequestBody ProdutoModel produtoModel) {
        return produtoService.salvar(produtoModel);
    }

    //atualizar o produto existente
    @PutMapping("{id}")
    public ProdutoModel atualizar(@RequestBody ProdutoModel produtoModel, @PathVariable Long id) {
        return produtoService.atualizar(produtoModel, id);
    }

    //deletar produto pelo id indicado
    @DeleteMapping("{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.deletar(id);
    }
}

