import java.util.Scanner;
public class Main {
    static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("digite seu nome: ");
        String nome = entrada.nextLine();
        System.out.println("Digite sua idade: ");
        int idade = entrada.nextInt();
        entrada.nextLine();
        System.out.println("voce possui Carteira? ");
        String Carteira = entrada.nextLine();
        boolean possuiCarteira = Boolean.parseBoolean(Carteira);
        if (idade >= 18 && possuiCarteira && (possuiCarteira || possuiCarteira)) {
            System.out.println("voce pode entrar! ");
        }else {
            System.out.println("voce nao pode entrar! ");
        }
    }
}
