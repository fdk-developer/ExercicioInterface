import java.util.Scanner;

public class Main {

    private static final Scanner scanner1 = new Scanner(System.in);

    public static void main(String[] args) {
        FormaGeometrica formaGeometrica;

        int opcao;
        while (true) {
            System.out.println("Informe a figura a ser calculada:");
            System.out.println("1 - Quadrado");
            System.out.println("2 - Retângulo");
            System.out.println("3 - Circulo");
            System.out.println("4 - Sair");

            opcao = scanner1.nextInt();

            if (opcao == 1) formaGeometrica = criarQuadrado();
            else if (opcao == 2) formaGeometrica = criarRetangulo();
            else if (opcao == 3) formaGeometrica = criarCirculo();
            else if (opcao == 4) {
                System.out.println("Até logo");
                break;
            } else {
                System.out.println("Opção inválida");
                continue;
            }

            System.out.println("O resultado do cálculo da área foi de " + formaGeometrica.getArea());
        }

    }

    private static FormaGeometrica criarQuadrado() {
        System.out.println("Informe os tamanhos dos lados:");
        var lado = scanner1.nextDouble();

        Quadrado quad1 = new Quadrado(lado);

        return quad1;

        // poderia ser direto
        //return new Quadrado(lado);
    }

    private static FormaGeometrica criarRetangulo() {
        System.out.println("Informe a base:");
        var base = scanner1.nextDouble();
        System.out.println("Informe a altura:");
        var altura = scanner1.nextDouble();

        return new Retangulo(altura, base);
    }

    private static FormaGeometrica criarCirculo() {
        System.out.println("Informe o raio:");
        var raio = scanner1.nextDouble();

        return new Circulo(raio);
    }





}