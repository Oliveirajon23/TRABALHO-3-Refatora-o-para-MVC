package com.jonathan.controller;

import com.jonathan.model.Pessoa;
import com.jonathan.view.PessoaView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PessoaController {
    private PessoaView view;
    private ObservableList<Pessoa> listaPessoas;

    public PessoaController(PessoaView view) {
        this.view = view;
        
        this.listaPessoas = FXCollections.observableArrayList();
        
        this.view.getTabela().setItems(listaPessoas);

        this.view.getBtnSalvar().setOnAction(event -> salvarPessoa());
        this.view.getBtnCancelar().setOnAction(event -> this.view.limparCampos());
    }

    private void salvarPessoa() {
        String nome = view.getNome();
        String cpf = view.getCpf();
        String email = view.getEmail();
        String telefone = view.getTelefone();

        if (nome.isEmpty() || cpf.isEmpty()) {
            System.out.println("Erro: Nome e CPF são obrigatórios!");
            return;
        }

        Pessoa novaPessoa = new Pessoa(nome, cpf, email, telefone);
        
        listaPessoas.add(novaPessoa);
        
        System.out.println("Registro salvo na tabela: " + nome);
        
        view.limparCampos();
    }
}