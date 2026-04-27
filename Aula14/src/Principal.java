public class Principal {
    public static void main(String[] args) {
        Arvore objArvore = new Arvore(3);

        for (int i = 0 ; i < 100 ; i++) {
            objArvore.inserir(i);
        }

        objArvore.imprimir();
    }
}
