package RankingJogadores;

public class Node {
    String nome;
    int pontuacao;
    Node left;
    Node right;

    Node(String nome, int pontuacao) {
        this.nome = nome;
        this.pontuacao = pontuacao;
    }
}
