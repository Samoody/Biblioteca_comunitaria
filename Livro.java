/**
 * Representa um livro da biblioteca.
 * Cada objeto guarda seus próprios dados e controla sua quantidade de exemplares.
 * Observação: conforme a atividade, não há construtor personalizado,
 * referência à própria instância, encapsulamento, getters ou setters.
 */
public class Livro {

    public String titulo;
    public String autor;
    public int ano;
    public int quantidade;

    /* Método com parâmetros: preenche os atributos do objeto */
    public void cadastrar(String nomeTitulo, String nomeAutor, int anoPublicacao, int exemplares) {
        titulo = nomeTitulo;
        autor = nomeAutor;
        ano = anoPublicacao;
        quantidade = exemplares;
    }

    /* Método sem parâmetros: o próprio objeto apresenta seus dados */
    public void exibir() {
        System.out.println("Livro: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano: " + ano);
        System.out.println("Disponíveis: " + quantidade);
    }

    /* Método que retorna valor: informa se o empréstimo foi concluído */
    public boolean emprestar(int exemplaresSolicitados) {
        if (exemplaresSolicitados <= 0) {
            System.out.println("Erro: a quantidade para empréstimo deve ser maior que zero.");
            return false;
        }

        if (exemplaresSolicitados > quantidade) {
            System.out.println("Erro: exemplares insuficientes. Disponíveis: " + quantidade);
            return false;
        }

        quantidade = quantidade - exemplaresSolicitados;
        return true;
    }

    /* Método que retorna valor: informa se a devolução foi concluída */
    public boolean devolver(int exemplaresDevolvidos) {
        if (exemplaresDevolvidos <= 0) {
            System.out.println("Erro: a quantidade para devolução deve ser maior que zero.");
            return false;
        }

        quantidade = quantidade + exemplaresDevolvidos;
        return true;
    }

    /* Comportamento do objeto que retorna verdadeiro ou falso */
    public boolean possuiExemplares() {
        return quantidade > 0;
    }

    /* Desafio opcional: menos de dois exemplares disponíveis */
    public boolean possuiPoucosExemplares() {
        return quantidade < 2;
    }
}
