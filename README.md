# Desafio DIO: Programação Orientada a Objetos em Java (Versão Interativa)

Este projeto é a implementação aprimorada do desafio proposto pela **Digital Innovation One (DIO)** para a prática dos conceitos de Programação Orientada a Objetos (POO) em Java. A principal melhoria é a adição de uma interface de linha de comando (CLI) interativa para gerenciar Devs, Bootcamps, Cursos e Mentorias.

## 🚀 Visão Geral do Projeto

O objetivo principal deste desafio é aplicar os quatro pilares da POO: **Abstração, Encapsulamento, Herança e Polimorfismo**, através da criação de um sistema para gerenciamento de Bootcamps, Cursos, Mentorias e Devs. Agora, com a CLI, é possível:

*   **Criar e gerenciar Devs**.
*   **Criar e gerenciar Bootcamps**.
*   **Adicionar Cursos e Mentorias**.
*   **Inscrever Devs em Bootcamps ou conteúdos específicos**.
*   **Acompanhar o progresso dos Devs** nos conteúdos.
*   **Visualizar o status completo de cada Dev**, incluindo conteúdos inscritos, concluídos e XP total.

### 💡 Conceitos Abordados

*   **Abstração**: Modelagem do domínio de um Bootcamp, Cursos, Mentorias e Devs.
*   **Encapsulamento**: Proteção dos dados e comportamentos das classes.
*   **Herança**: Reuso de código através da criação de uma classe base `Conteudo`.
*   **Polimorfismo**: Implementação de diferentes comportamentos para o método `calcularXp()` em `Curso` e `Mentoria`.
*   **Coleções Java**: Utilização de `Set` para gerenciar listas de Devs, Bootcamps e Conteúdos, garantindo unicidade.
*   **Interatividade CLI**: Implementação de um menu de console para interação com o usuário.

## 🛠️ Tecnologias Utilizadas

*   **Linguagem**: Java 11 (ou superior)
*   **IDE**: IntelliJ IDEA (recomendado, mas qualquer IDE Java serve)
*   **Controle de Versão**: Git e GitHub

## 📂 Estrutura do Projeto

```
desafio-poo-dio/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── dio/
│                   └── desafp/
│                       ├── dominio/
│                       │   ├── Bootcamp.java
│                       │   ├── Conteudo.java
│                       │   ├── Curso.java
│                       │   ├── Dev.java
│                       │   └── Mentoria.java
│                       └── Main.java
├── out/
│   └── production/
│       └── desafio-poo-dio/ (classes compiladas)
├── README.md
├── MANUAL_DE_TESTES.md
└── .gitignore
```

## ⚙️ Como Executar o Projeto

### Pré-requisitos

Certifique-se de ter o Java Development Kit (JDK) 11 ou superior instalado em sua máquina.

### Passos para Execução

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/cami-la/desafio-poo-dio.git
    cd desafio-poo-dio
    ```

2.  **Compile as classes Java:**
    Navegue até a raiz do projeto `desafio-poo-dio` e execute o seguinte comando para compilar as classes:
    ```bash
    javac -d out/production/desafio-poo-dio src/main/java/com/dio/desafp/dominio/*.java src/main/java/com/dio/desafp/*.java
    ```

3.  **Execute a aplicação:**
    Após a compilação, execute a classe `Main`:
    ```bash
    java -cp out/production/desafio-poo-dio com.dio.desafp.Main
    ```

4.  **Interaja com o Menu CLI:**
    A aplicação agora apresentará um menu interativo no terminal. Siga as opções para criar Devs, Bootcamps, adicionar conteúdos, inscrever Devs e visualizar seus status.

## 📝 Manual de Testes

Para detalhes sobre como testar a aplicação e os resultados esperados, consulte o arquivo `MANUAL_DE_TESTES.md`.

## 🤝 Contribuição

Este projeto foi desenvolvido como parte de um desafio educacional. Contribuições são bem-vindas para melhorias ou correções. Sinta-se à vontade para abrir `issues` ou enviar `pull requests`.

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes. (Não incluído neste momento, mas pode ser adicionado posteriormente).

---

