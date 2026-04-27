public class No {
    // Propriedades da classe
    private int[] vetorChave = null;
    private No[] vetorFilho = null;
    private boolean folha = true;
    private int qtdChaves = 0;

    // Método construtor da classe
    public No(int tamanho) {
        vetorChave = new int[tamanho];
        vetorFilho = new No[tamanho + 1];
    }

    // Métodos de acesso da classe
    public int[] getVetorChave() {
        return vetorChave;
    }

    public void setVetorChave(int[] vetorChave) {
        this.vetorChave = vetorChave;
    }

    public No[] getVetorFilho() {
        return vetorFilho;
    }

    public void setVetorFilho(No[] vetorFilho) {
        this.vetorFilho = vetorFilho;
    }

    public boolean isFolha() {
        return folha;
    }

    public void setFolha(boolean folha) {
        this.folha = folha;
    }

    public int getQtdChaves() {
        return qtdChaves;
    }

    public void setQtdChaves(int qtdChaves) {
        this.qtdChaves = qtdChaves;
    }

    // Métodos da classe
    public void setFilho(int indice, No filho) {
        vetorFilho[indice] = filho;
    }

    public No getFilho(int indice) {
        return vetorFilho[indice];
    }

    public void setChave(int indice, int chave) {
        vetorChave[indice] = chave;
    }

    public int getChave(int indice) {
        return vetorChave[indice];
    }

    public boolean estaCheia() {
        return (getQtdChaves() == vetorChave.length);
    }

    public void inserir(int numero, No filho) {
        for (int i = qtdChaves ; i >= 0 ; i--) {
            if (numero > vetorChave[i]) {
                // Inserção
                vetorChave[i] = numero;
                vetorFilho[i + 1] = filho;
                qtdChaves++;
                return;
            }
            // Deslocamento
            vetorChave[i + 1] = vetorChave[i];
            vetorFilho[i + 2] = vetorFilho[i + 1];
        }
    }
}