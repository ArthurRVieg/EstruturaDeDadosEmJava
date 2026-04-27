public class No {
    //Propriedades da classe
    private int numero = 0;
    private No esqueda = null;
    private No direita = null;

    // Métodos construtores da classe
    public No() {
        super();
    }

    public No(int numero, No esqueda, No direita) {
        super();
        this.numero = numero;
        this.esqueda = esqueda;
        this.direita = direita;
    }

    // Métodos de acesso da classe
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public No getEsqueda() {
        return esqueda;
    }

    public void setEsqueda(No esqueda) {
        this.esqueda = esqueda;
    }

    public No getDireita() {
        return direita;
    }

    public void setDireita(No direita) {
        this.direita = direita;
    }
}
