package dev.java10x.CadastroDeNinjas;

import jakarta.persistence.*;

// Entity transforma uma classe inteira em unma entidade para banco de dados
@Entity
//Table cria as colunas por ex: Nome, idade e e-mail..
// JPA= Java Persistence API
@Table(name = "tb_Cadastro")
public class NinjaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    String nome;
    String email;
    int idade;

    public NinjaModel(String nome, String email, int idade) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
