public class Arvore {
    // Propriedades da classe
    private No raiz = null;

    // Métodos da classe
    public void inserir(int numero) {
        raiz = inserir(raiz, numero);
    }

    private No inserir(No raiz, int numero) {
        // Cenário fácil: árvore vazia
        if (raiz == null) {
            return new No(numero, null, null);
        }

        // Cenário difícil: árvore NÃO vazia
        if (raiz.getNumero() > numero) {
            raiz.setEsqueda(inserir(raiz.getEsqueda(), numero));
        } else {
            raiz.setDireita(inserir(raiz.getDireita(), numero));
        }

        return raiz;
    }

    public void procurar(int numero) {
        procurar(raiz, numero, "raiz");
    }

    private void procurar(No raiz, int numero, String endereco) {
        // Cenário MUITO fácil: árvore vazia
        if (raiz == null) {
            System.out.println("Não encontrei o número !");
            return;
        }

        // Cenário fácil: O número está na raiz
        if (raiz.getNumero() == numero) {
            System.out.println("Parabéns !!! Encontrei o número no endereço: " + endereco);
            return;
        }

        // Cenário difícil: O número não está na raiz, tem de procurar
        if (raiz.getNumero() > numero) {
            procurar(raiz.getEsqueda(), numero, endereco + ", esquerda");
        } else {
            procurar(raiz.getDireita(), numero, endereco + ", direita");
        }
    }

    public void navegarEmOrdem() {
        navegarEmOrdem(raiz);
    }

    private void navegarEmOrdem(No raiz) {
        if (raiz == null) return;

        navegarEmOrdem(raiz.getEsqueda());
        System.out.println(raiz.getNumero());
        navegarEmOrdem(raiz.getDireita());
    }
}
