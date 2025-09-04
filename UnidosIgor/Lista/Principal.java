package Lista;

public class Principal {
    public static void main(String[] args) {
        Lista l = new Lista();

        System.out.println("Adicionando no começo:");
        l.adicionaNoComeco(10);
        l.adicionaNoComeco(20);
        l.adicionaNoComeco(30);
        l.listar(); 

        System.out.println("\nAdicionando no fim:");
        l.adicionaNoFim(40);
        l.adicionaNoFim(50);
        l.listar(); 

        System.out.println("\nAdicionando na posição 2:");
        l.adiciona(2, 99);
        l.listar();

        System.out.println("\nRemovendo do começo:");
        l.removeDoComeco();
        l.listar(); 

        System.out.println("\nRemovendo do fim:");
        l.removeDoFim();
        l.listar(); 

        System.out.println("\nRemovendo posição 1:");
        l.remove(1);
        l.listar();
    }
}
