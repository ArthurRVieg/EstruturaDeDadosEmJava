public class Arvore {
    // Propriedades da classe
    private No raiz = null;

    // Métodos da classe
    private No rotacionarEsquerda(No pai) {
        No filho = pai.getDireita();
        pai.setDireita(filho.getEsquerda());
        filho.setEsquerda(pai);

        filho.setVermelho(pai.isVermelho());
        pai.setVermelho(true);

        return filho;
    }

    private No rotacionarDireita(No pai) {
        No filho = pai.getEsquerda();
        pai.setEsquerda(filho.getDireita());
        filho.setDireita(pai);

        filho.setVermelho(pai.isVermelho());
        pai.setVermelho(true);

        return filho;
    }

    private void subirVermelho(No pai) {
        pai.setVermelho(true);
        pai.getEsquerda().setVermelho(false);
        pai.getDireita().setVermelho(false);
    }

    private boolean isVermelho(No objNo) {
        if (objNo == null) return false;
        return objNo.isVermelho();
    }

    public void inserir(int numero) {
        raiz = inserir(raiz,  numero);
    }

    private No inserir(No raiz, int numero) {
        // Caso fácil: árvore vazia
        if (raiz == null) {
            return new No(numero, true, null, null);
        }

        // Caso difícil: árvore Não vazia
        if (raiz.getNumero() > numero) {
            raiz.setEsquerda(inserir(raiz.getEsquerda(), numero));
        } else {
            raiz.setDireita(inserir(raiz.getDireita(), numero));
        }

        // Balanceamento da árvore
        if ((! isVermelho(raiz.getEsquerda())) && (isVermelho(raiz.getDireita()))) {
            raiz = rotacionarEsquerda(raiz);
        }
        if ((isVermelho(raiz.getEsquerda())) && (isVermelho(raiz.getEsquerda().getEsquerda()))) {
            raiz = rotacionarDireita(raiz);
        }
        if ((isVermelho(raiz.getEsquerda())) && (isVermelho(raiz.getDireita()))) {
            subirVermelho(raiz);
        }

        return raiz;
    }

    public void imprimir() {
        imprimir(raiz, "");
    }

    private void imprimir(No raiz, String indentacao) {
        if (raiz == null) return;

        System.out.println(indentacao + raiz.getNumero());
        imprimir(raiz.getEsquerda(), indentacao + "---");
        imprimir(raiz.getDireita(), indentacao + "---");
    }
}
