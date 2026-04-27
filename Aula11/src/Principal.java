import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Arvore objArvore = new Arvore();
        int procurado = -1;

        for (int i = 0 ; i < 220000000 ; i++) {
            objArvore.inserir((int) (220000000 * Math.random()));
        }

        do {
            System.out.print("Digite um número a ser procurado: ");
            procurado = sc.nextInt();

            objArvore.procurar(procurado);
        } while (procurado != -1);

        sc.close();

        objArvore.navegarEmOrdem();
    }
}
