import java.util.Scanner;

/**
 * Coordena o cadastro, o menu e as operações sobre os três objetos Livro.
 * A lógica de empréstimo, devolução e disponibilidade fica nos objetos Livro.
 */
public class Biblioteca {

    public Livro livro1;
    public Livro livro2;
    public Livro livro3;
    public Scanner teclado;

    public void inicializar() {
        livro1 = new Livro();
        livro2 = new Livro();
        livro3 = new Livro();
        teclado = new Scanner(System.in);

        System.out.println("===== CADASTRO DE LIVROS =====");
        cadastrarLivro(livro1, 1);
        cadastrarLivro(livro2, 2);
        cadastrarLivro(livro3, 3);
    }

    public void cadastrarLivro(Livro livro, int numero) {
        System.out.println("--- Livro " + numero + " ---");

        System.out.print("Título do livro: ");
        String titulo = teclado.nextLine();

        System.out.print("Nome do autor: ");
        String autor = teclado.nextLine();

        int ano = lerInteiro("Ano de publicação: ");
        int exemplares = lerInteiro("Quantidade de exemplares disponíveis: ");

        while (exemplares < 0) {
            exemplares = lerInteiro("A quantidade não pode ser negativa. Informe novamente: ");
        }

        livro.cadastrar(titulo, autor, ano, exemplares);
        System.out.println();
    }

    /* Leitura segura de números inteiros */
    public int lerInteiro(String mensagem) {
        System.out.print(mensagem);

        while (true) {
            String entrada = teclado.nextLine();
            try {
                return Integer.parseInt(entrada.trim());
            } catch (NumberFormatException erro) {
                System.out.print("Valor inválido. Digite um número inteiro: ");
            }
        }
    }

    /* Retorna um dos três objetos Livro escolhidos pelo usuário */
    public Livro selecionarLivro() {
        int opcao = lerInteiro("Selecione o livro (1 a 3): ");

        while (opcao < 1 || opcao > 3) {
            opcao = lerInteiro("Opção inválida. Selecione o livro (1 a 3): ");
        }

        if (opcao == 1) {
            return livro1;
        }
        if (opcao == 2) {
            return livro2;
        }
        return livro3;
    }

    public void exibirLivros() {
        System.out.println("===== CONSULTA DE LIVROS =====");
        livro1.exibir();
        System.out.println();
        livro2.exibir();
        System.out.println();
        livro3.exibir();
        System.out.println();
    }

    public void registrarEmprestimo() {
        Livro escolhido = selecionarLivro();
        int quantidade = lerInteiro("Quantidade para empréstimo: ");

        if (escolhido.emprestar(quantidade)) {
            System.out.println("Empréstimo realizado com sucesso!");
            verificarAlerta(escolhido);
        }
    }

    public void registrarDevolucao() {
        Livro escolhido = selecionarLivro();
        int quantidade = lerInteiro("Quantidade para devolução: ");

        if (escolhido.devolver(quantidade)) {
            System.out.println("Devolução realizada com sucesso!");
        }
    }

    public void consultarDisponibilidade() {
        Livro escolhido = selecionarLivro();

        if (escolhido.possuiExemplares()) {
            System.out.println("Existem exemplares disponíveis: " + escolhido.quantidade);
        } else {
            System.out.println("Não existem exemplares disponíveis no momento.");
        }

        verificarAlerta(escolhido);
    }

    /* Desafio opcional */
    public void verificarAlerta(Livro livroVerificado) {
        if (livroVerificado.possuiPoucosExemplares()) {
            System.out.println("ALERTA: menos de dois exemplares disponíveis!");
        }
    }

    /* Método que retorna valor */
    public int totalExemplares() {
        return livro1.quantidade + livro2.quantidade + livro3.quantidade;
    }

    public void consultarTotal() {
        System.out.println("Total de exemplares disponíveis: " + totalExemplares());
    }

    public void exibirMenu() {
        System.out.println("===== SISTEMA DE BIBLIOTECA =====");
        System.out.println("1 - Consultar livros");
        System.out.println("2 - Registrar empréstimo");
        System.out.println("3 - Registrar devolução");
        System.out.println("4 - Consultar disponibilidade");
        System.out.println("5 - Consultar total de exemplares");
        System.out.println("0 - Encerrar");
    }

    /* Estrutura de repetição que mantém o menu funcionando */
    public void executar() {
        inicializar();

        int opcao;
        do {
            System.out.println();
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            if (opcao == 1) {
                exibirLivros();
            } else if (opcao == 2) {
                registrarEmprestimo();
            } else if (opcao == 3) {
                registrarDevolucao();
            } else if (opcao == 4) {
                consultarDisponibilidade();
            } else if (opcao == 5) {
                consultarTotal();
            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema. Até logo!");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        teclado.close();
    }
}
