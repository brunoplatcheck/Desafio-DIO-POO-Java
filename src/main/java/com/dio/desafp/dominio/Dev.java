package com.dio.desafp.dominio;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class Dev {

    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public void inscreverBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    public void inscreverConteudo(Conteudo conteudo) {
        if (this.conteudosInscritos.contains(conteudo)) {
            System.out.println("Você já está inscrito neste conteúdo!");
        } else {
            this.conteudosInscritos.add(conteudo);
            System.out.println("Conteúdo " + conteudo.getTitulo() + " inscrito com sucesso!");
        }
    }

    public void progredir() {
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if (conteudo.isPresent()) {
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
            System.out.println("Conteúdo " + conteudo.get().getTitulo() + " concluído!");
        } else {
            System.err.println("Você não está matriculado em nenhum conteúdo para progredir!");
        }
    }

    public double calcularTotalXp() {
        return this.conteudosConcluidos
                .stream()
                .mapToDouble(Conteudo::calcularXp)
                .sum();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    public String getStatus() {
        return "Conteúdos Inscritos: " + conteudosInscritos.stream().map(Conteudo::getTitulo).collect(Collectors.joining(", ")) +
               "\nConteúdos Concluídos: " + conteudosConcluidos.stream().map(Conteudo::getTitulo).collect(Collectors.joining(", ")) +
               "\nXP Total: " + calcularTotalXp();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dev dev = (Dev) o;
        return Objects.equals(nome, dev.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }

    @Override
    public String toString() {
        return "Dev{" +
                "nome=\'" + nome + "\'" +
                '}';
    }
}

