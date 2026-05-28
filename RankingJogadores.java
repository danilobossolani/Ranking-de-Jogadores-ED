package RankingJogadores;

public class RankingJogadores {
    public Node root;

    public void cadastrar(String nome, int pontuacao) {
        root = cadastrar(root, nome, pontuacao);
    }

    private Node cadastrar(Node node, String nome, int pontuacao) {
        if (node == null) return new Node(nome, pontuacao);
        if (pontuacao < node.pontuacao)
            node.left = cadastrar(node.left, nome, pontuacao);
        else
            node.right = cadastrar(node.right, nome, pontuacao);
        return node;
    }

    public void remover(String nome) {
        root = remover(root, nome);
    }

    private Node remover(Node node, String nome) {
        if (node == null) return null;
        if (nome.equals(node.nome)) {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node menor = node.right;
            while (menor.left != null) menor = menor.left;
            node.nome = menor.nome;
            node.pontuacao = menor.pontuacao;
            node.right = remover(node.right, menor.nome);
        } else {
            node.left = remover(node.left, nome);
            node.right = remover(node.right, nome);
        }
        return node;
    }

    public void atualizar(String nome, int novaPontuacao) {
        remover(nome);
        cadastrar(nome, novaPontuacao);
    }

    public Node buscarPorNome(String nome) {
        return buscarPorNome(root, nome);
    }

    private Node buscarPorNome(Node node, String nome) {
        if (node == null) return null;
        if (nome.equals(node.nome)) return node;
        Node esq = buscarPorNome(node.left, nome);
        if (esq != null) return esq;
        return buscarPorNome(node.right, nome);
    }

    public void exibirCrescente() {
        exibirCrescente(root);
    }

    private void exibirCrescente(Node node) {
        if (node == null) return;
        exibirCrescente(node.left);
        System.out.println(node.nome + " - " + node.pontuacao + " pts");
        exibirCrescente(node.right);
    }

    public void exibirDecrescente() {
        exibirDecrescente(root);
    }

    private void exibirDecrescente(Node node) {
        if (node == null) return;
        exibirDecrescente(node.right);
        System.out.println(node.nome + " - " + node.pontuacao + " pts");
        exibirDecrescente(node.left);
    }
}
