package br.com.cadUser;

import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.enterprise.context.RequestScoped;

@Named
@RequestScoped
public class Pessoa {

    private String nome;
    private List<String> listaNomes = new ArrayList<>();

    // ── Getters e Setters ──────────────────────────────────────────────────

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getListaNomes() {
        return listaNomes;
    }

    public void setListaNomes(List<String> listaNomes) {
        this.listaNomes = listaNomes;
    }

    // ── Método de ação ─────────────────────────────────────────────────────

    /**
     * Adiciona o nome digitado à lista e limpa o campo.
     */
    public void cadastrar() {
        if (nome != null && !nome.trim().isEmpty()) {
            listaNomes.add(nome.trim());
            nome = ""; // limpa o campo após o cadastro
        }
    }

}
