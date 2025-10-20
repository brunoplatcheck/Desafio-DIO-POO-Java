package com.dio.desafp;

import com.dio.desafp.dominio.Bootcamp;
import com.dio.desafp.dominio.Conteudo;
import com.dio.desafp.dominio.Curso;
import com.dio.desafp.dominio.Dev;
import com.dio.desafp.dominio.Mentoria;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Optional;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    private static Set<Bootcamp> bootcamps = new HashSet<>();
    private static Set<Dev> devs = new HashSet<>();
    private static Set<Conteudo> conteudosDisponiveis = new HashSet<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Conteúdos iniciais para demonstração
        Curso curso1 = new Curso();
        curso1.setTitulo("curso java");
        curso1.setDescricao("descrição curso java");
        curso1.setCargaHoraria(8);
        conteudosDisponiveis.add(curso1);

        Curso curso2 = new Curso();
        curso2.setTitulo("curso js");
        curso2.setDescricao("descrição curso js");
        curso2.setCargaHoraria(4);
        conteudosDisponiveis.add(curso2);

        Mentoria mentoria = new Mentoria();
        mentoria.setTitulo("mentoria de java");
        mentoria.setDescricao("descrição mentoria java");
        mentoria.setData(LocalDate.now());
        conteudosDisponiveis.add(mentoria);

        Bootcamp bootcampJava = new Bootcamp();
        bootcampJava.setNome("Bootcamp Java Developer");
        bootcampJava.setDescricao("Descrição Bootcamp Java Developer");
        bootcampJava.getConteudos().add(curso1);
        bootcampJava.getConteudos().add(curso2);
        bootcampJava.getConteudos().add(mentoria);
        bootcamps.add(bootcampJava);

        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a nova linha

            switch (opcao) {
                case 1:
                    criarDev();
                    break;
                case 2:
                    criarBootcamp();
                    break;
                case 3:
                    adicionarConteudo();
                    break;
                case 4:
                    inscreverDevEmBootcamp();
                    break;
                case 5:
                    inscreverDevEmConteudo();
                    break;
                case 6:
                    progredirDev();
                    break;
                case 7:
                    visualizarStatusDev();
                    break;
                case 8:
                    listarDevs();
                    break;
                case 9:
                    listarBootcamps();
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até mais!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println("\nPressione Enter para continuar...");
            scanner.nextLine();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== MENU PRINCIPAL =====");
        System.out.println("1. Criar novo Dev");
        System.out.println("2. Criar novo Bootcamp");
        System.out.println("3. Adicionar Conteúdo (Curso/Mentoria)");
        System.out.println("4. Inscrever Dev em Bootcamp");
        System.out.println("5. Inscrever Dev em Conteúdo Específico");
        System.out.println("6. Progredir Dev em Conteúdo");
        System.out.println("7. Visualizar Status de um Dev");
        System.out.println("8. Listar todos os Devs");
        System.out.println("9. Listar todos os Bootcamps");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void criarDev() {
        System.out.print("Digite o nome do Dev: ");
        String nomeDev = scanner.nextLine();
        Dev dev = new Dev();
        dev.setNome(nomeDev);
        devs.add(dev);
        System.out.println("Dev " + nomeDev + " criado com sucesso!");
    }

    private static void criarBootcamp() {
        System.out.print("Digite o nome do Bootcamp: ");
        String nomeBootcamp = scanner.nextLine();
        System.out.print("Digite a descrição do Bootcamp: ");
        String descricaoBootcamp = scanner.nextLine();

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome(nomeBootcamp);
        bootcamp.setDescricao(descricaoBootcamp);

        System.out.println("Bootcamp criado. Deseja adicionar conteúdos agora? (s/n)");
        String resposta = scanner.nextLine();
        if (resposta.equalsIgnoreCase("s")) {
            adicionarConteudosAoBootcamp(bootcamp);
        }

        bootcamps.add(bootcamp);
        System.out.println("Bootcamp " + nomeBootcamp + " criado com sucesso!");
    }

    private static void adicionarConteudo() {
        System.out.println("Qual tipo de conteúdo deseja adicionar? (1-Curso, 2-Mentoria)");
        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Digite o título do conteúdo: ");
        String titulo = scanner.nextLine();
        System.out.print("Digite a descrição do conteúdo: ");
        String descricao = scanner.nextLine();

        if (tipo == 1) {
            System.out.print("Digite a carga horária do curso: ");
            int cargaHoraria = scanner.nextInt();
            scanner.nextLine();
            Curso curso = new Curso();
            curso.setTitulo(titulo);
            curso.setDescricao(descricao);
            curso.setCargaHoraria(cargaHoraria);
            conteudosDisponiveis.add(curso);
            System.out.println("Curso adicionado com sucesso!");
        } else if (tipo == 2) {
            Mentoria mentoria = new Mentoria();
            mentoria.setTitulo(titulo);
            mentoria.setDescricao(descricao);
            mentoria.setData(LocalDate.now());
            conteudosDisponiveis.add(mentoria);
            System.out.println("Mentoria adicionada com sucesso!");
        } else {
            System.out.println("Tipo de conteúdo inválido.");
        }
    }

    private static void adicionarConteudosAoBootcamp(Bootcamp bootcamp) {
        if (conteudosDisponiveis.isEmpty()) {
            System.out.println("Não há conteúdos disponíveis para adicionar.");
            return;
        }

        System.out.println("Conteúdos disponíveis:");
        int i = 1;
        for (Conteudo c : conteudosDisponiveis) {
            System.out.println(i++ + ". " + c.getTitulo() + " (" + (c instanceof Curso ? "Curso" : "Mentoria") + ")");
        }

        System.out.println("Digite os números dos conteúdos a adicionar (separados por vírgula), ou 0 para finalizar:");
        String input = scanner.nextLine();
        String[] indices = input.split(",");

        for (String idxStr : indices) {
            try {
                int idx = Integer.parseInt(idxStr.trim());
                if (idx == 0) continue;
                if (idx > 0 && idx <= conteudosDisponiveis.size()) {
                    Conteudo conteudoSelecionado = (Conteudo) conteudosDisponiveis.toArray()[idx - 1];
                    bootcamp.getConteudos().add(conteudoSelecionado);
                    System.out.println("Conteúdo \"" + conteudoSelecionado.getTitulo() + "\" adicionado ao bootcamp.");
                } else {
                    System.out.println("Índice inválido: " + idx);
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: " + idxStr);
            }
        }
    }

    private static void inscreverDevEmBootcamp() {
        if (devs.isEmpty() || bootcamps.isEmpty()) {
            System.out.println("É necessário ter Devs e Bootcamps criados para realizar a inscrição.");
            return;
        }

        Dev devSelecionado = selecionarDev();
        if (devSelecionado == null) return;

        Bootcamp bootcampSelecionado = selecionarBootcamp();
        if (bootcampSelecionado == null) return;

        devSelecionado.inscreverBootcamp(bootcampSelecionado);
        System.out.println("Dev " + devSelecionado.getNome() + " inscrito no Bootcamp " + bootcampSelecionado.getNome() + " com sucesso!");
    }

    private static void inscreverDevEmConteudo() {
        if (devs.isEmpty() || conteudosDisponiveis.isEmpty()) {
            System.out.println("É necessário ter Devs e Conteúdos criados para realizar a inscrição.");
            return;
        }

        Dev devSelecionado = selecionarDev();
        if (devSelecionado == null) return;

        Conteudo conteudoSelecionado = selecionarConteudo();
        if (conteudoSelecionado == null) return;

        devSelecionado.inscreverConteudo(conteudoSelecionado);
    }

    private static void progredirDev() {
        if (devs.isEmpty()) {
            System.out.println("Não há Devs para progredir.");
            return;
        }

        Dev devSelecionado = selecionarDev();
        if (devSelecionado == null) return;

        devSelecionado.progredir();
    }

    private static void visualizarStatusDev() {
        if (devs.isEmpty()) {
            System.out.println("Não há Devs para visualizar.");
            return;
        }

        Dev devSelecionado = selecionarDev();
        if (devSelecionado == null) return;

        System.out.println("\n--- Status de " + devSelecionado.getNome() + " ---");
        System.out.println(devSelecionado.getStatus());
        System.out.println("-------------------------");
    }

    private static void listarDevs() {
        if (devs.isEmpty()) {
            System.out.println("Nenhum Dev cadastrado.");
            return;
        }
        System.out.println("\n--- Devs Cadastrados ---");
        devs.forEach(dev -> System.out.println("- " + dev.getNome()));
        System.out.println("------------------------");
    }

    private static void listarBootcamps() {
        if (bootcamps.isEmpty()) {
            System.out.println("Nenhum Bootcamp cadastrado.");
            return;
        }
        System.out.println("\n--- Bootcamps Cadastrados ---");
        bootcamps.forEach(bootcamp -> {
            System.out.println("- " + bootcamp.getNome() + ": " + bootcamp.getDescricao());
            System.out.println("  Conteúdos: " + bootcamp.getConteudos().stream().map(Conteudo::getTitulo).collect(Collectors.joining(", ")));
        });
        System.out.println("-----------------------------");
    }

    private static Dev selecionarDev() {
        if (devs.isEmpty()) {
            System.out.println("Nenhum Dev cadastrado.");
            return null;
        }
        System.out.println("Devs disponíveis:");
        int i = 1;
        for (Dev d : devs) {
            System.out.println(i++ + ". " + d.getNome());
        }
        System.out.print("Selecione o Dev pelo número: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index > 0 && index <= devs.size()) {
            return (Dev) devs.toArray()[index - 1];
        } else {
            System.out.println("Seleção inválida.");
            return null;
        }
    }

    private static Bootcamp selecionarBootcamp() {
        if (bootcamps.isEmpty()) {
            System.out.println("Nenhum Bootcamp cadastrado.");
            return null;
        }
        System.out.println("Bootcamps disponíveis:");
        int i = 1;
        for (Bootcamp b : bootcamps) {
            System.out.println(i++ + ". " + b.getNome());
        }
        System.out.print("Selecione o Bootcamp pelo número: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index > 0 && index <= bootcamps.size()) {
            return (Bootcamp) bootcamps.toArray()[index - 1];
        } else {
            System.out.println("Seleção inválida.");
            return null;
        }
    }

    private static Conteudo selecionarConteudo() {
        if (conteudosDisponiveis.isEmpty()) {
            System.out.println("Nenhum Conteúdo disponível.");
            return null;
        }
        System.out.println("Conteúdos disponíveis:");
        int i = 1;
        for (Conteudo c : conteudosDisponiveis) {
            System.out.println(i++ + ". " + c.getTitulo() + " (" + (c instanceof Curso ? "Curso" : "Mentoria") + ")");
        }
        System.out.print("Selecione o Conteúdo pelo número: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index > 0 && index <= conteudosDisponiveis.size()) {
            return (Conteudo) conteudosDisponiveis.toArray()[index - 1];
        } else {
            System.out.println("Seleção inválida.");
            return null;
        }
    }
}

