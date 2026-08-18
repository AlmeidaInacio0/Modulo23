import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Produto televisao = new Produto("Televisão", 2350);
        Produto radio =  new Produto("Radio", 150);
        Produto videogame = new Produto("Video Game", 4500);
        Produto tablet = new Produto("Tablet", 1200);
        Produto celular = new Produto("Celular", 15000);

        Produto[] compras = new Produto[100];

        int quantidadeDeCompras =0;

        int qtdTelevisao = 0;
        int qtdRadio = 0;
        int qtdVideogame = 0;
        int qtdTablet = 0;
        int qtdCelular = 0;

        double total = 0;

        int opcao;
        int quantidade;
        boolean continuar = true;
        while (continuar) {
            System.out.println("=====Olá seja bem vindo a loja=====");
            System.out.println("Escolha quanto itens desejar");
            System.out.println("1- Televisão R$:2,350");
            System.out.println("2- Rádio R$:150");
            System.out.println("3- Video Game R$:4,500");
            System.out.println("4- Tablet R$:1,200");
            System.out.println("5- Celular R$:15,000");
            System.out.println("0- Sair");

            switch (opcao = sc.nextInt()) {
                case 1:
                    System.out.println("Quantas televisões deseja comprar?");
                    quantidade = sc.nextInt();

                    if(quantidade >0){
                        for (int i = 0; i < quantidade; i++) {
                            compras[quantidadeDeCompras] = televisao;
                            quantidadeDeCompras++;
                        }
                        qtdTelevisao += quantidade;
                    }else
                        System.out.println("Quantidade inavalida");
                    break;
                case 2:
                    System.out.println("Quantos rádios deseja comprar?");
                    quantidade = sc.nextInt();

                    if(quantidade >0){
                        for (int i = 0; i < quantidade; i++) {
                            compras[quantidadeDeCompras] = radio;
                            quantidadeDeCompras++;
                        }
                        qtdRadio += quantidade;
                    }else
                        System.out.println("Quantidade inavalida");
                    break;
                case 3:
                    System.out.println("Quantos videosgame deseja comprar?");
                    quantidade = sc.nextInt();

                    if(quantidade >0){
                        for (int i = 0; i < quantidade; i++) {
                            compras[quantidadeDeCompras] = videogame;
                            quantidadeDeCompras++;
                        }
                        qtdVideogame += quantidade;
                    }else
                        System.out.println("Quantidade inavalida");
                    break;
                case 4:
                    System.out.println("Quantos tablets deseja comprar?");
                    quantidade = sc.nextInt();
                    if(quantidade >0){
                        for (int i = 0; i < quantidade; i++) {
                            compras[quantidadeDeCompras] = tablet;
                            quantidadeDeCompras++;
                        }
                        qtdTablet += quantidade;
                    }else
                        System.out.println("Quantidade inavalida");
                    break;
                case 5:
                    System.out.println("Quantos celulars deseja comprar?");
                    quantidade = sc.nextInt();
                    if(quantidade >0){
                        for (int i = 0; i < quantidade; i++) {
                            compras[quantidadeDeCompras] = celular;
                            quantidadeDeCompras++;
                        }
                        qtdCelular += quantidade;
                    }else
                        System.out.println("Quantidade inavalida");
                    break;
                case 0:
                    continuar = false;
                    break;
            }
        }

        for (int i =0; i< quantidadeDeCompras; i++){
            total += compras[i].preco;
        }
        System.out.println("\n===== RESUMO DA COMPRA =====");

        if (qtdTelevisao > 0) {
            System.out.println("Televisão: " + qtdTelevisao);
        }

        if (qtdRadio > 0) {
            System.out.println("Rádio: " + qtdRadio);
        }

        if (qtdVideogame > 0) {
            System.out.println("Video Game: " + qtdVideogame);
        }

        if (qtdTablet > 0) {
            System.out.println("Tablet: " + qtdTablet);
        }

        if (qtdCelular > 0) {
            System.out.println("Celular: " + qtdCelular);
        }

        System.out.printf("Preço final: R$ %.2f%n", total);

        System.out.println("============================");
        System.out.println("Obrigado pela compra!");

        sc.close();
    }
}