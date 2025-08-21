import java.util.Scanner;

public class CalculadoraIMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o seu peso (kg): ");
        String pesoStr = sc.next().replace(",", ".");
        double peso = Double.parseDouble(pesoStr);

        System.out.print("Digite a sua altura (m): ");
        String alturaStr = sc.next().replace(",", ".");
        double altura = Double.parseDouble(alturaStr);

        // Cálculo do IMC
        double imc = peso / (altura * altura);

        // Exibição do resultado
        System.out.printf("Seu IMC é: %.2f%n", imc);

        // Classificação
        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc < 24.9) {
            System.out.println("Classificação: Peso normal");
        } else if (imc < 29.9) {
            System.out.println("Classificação: Sobrepeso");
        } else if (imc < 34.9) {
            System.out.println("Classificação: Obesidade grau I");
        } else if (imc < 39.9) {
            System.out.println("Classificação: Obesidade grau II");
        } else {
            System.out.println("Classificação: Obesidade grau III (mórbida)");
        }

        sc.close();
    }
}
