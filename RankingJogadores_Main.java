package RankingJogadores;
public class RankingJogadores_Main {
    public static void main(String[] args) {
        RankingJogadores ranking = new RankingJogadores();

        ranking.cadastrar("Ana", 1500);
        ranking.cadastrar("Bruno", 3200);
        ranking.cadastrar("Carla", 800);
        ranking.cadastrar("Diego", 2100);

        System.out.println("-- Ranking crescente --");
        ranking.exibirCrescente();

        System.out.println("\n-- Ranking decrescente --");
        ranking.exibirDecrescente();

        System.out.println("\n-- Atualizar Bruno para 500 --");
        ranking.atualizar("Bruno", 500);
        ranking.exibirCrescente();

        System.out.println("\n-- Buscar Carla --");
        Node jogador = ranking.buscarPorNome("Carla");
        if (jogador != null)
            System.out.println("Encontrado: " + jogador.nome + " - " + jogador.pontuacao);

        System.out.println("\n-- Remover Diego --");
        ranking.remover("Diego");
        ranking.exibirCrescente();
    }
}