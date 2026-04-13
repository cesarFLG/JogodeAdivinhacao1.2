package org.example;

import java.util.Scanner;

public class NumeroAdivinhacao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String jogarNovamente;

        System.out.println("Jogo De Adivinhacao");

        do {

            jogar(scanner);

            System.out.print("\nDeseja jogar novamente? (s/n): ");
            jogarNovamente = scanner.next().toLowerCase();

        } while (jogarNovamente.equals("s") || jogarNovamente.equals("sim"));

        System.out.println("\nObrigado por jogar! Até mais! 🎮");
        scanner.close();
    }

    public static void jogar(Scanner scanner) {
        int numeroSecreto = (int) (Math.random() * 100) + 1;
        int tentativas = 0;
        int palpite;
        boolean acertou = false;
        int maxTentativas = 10;

        System.out.println("\nBem-vindo ao jogo de adivinhação!");
        System.out.println("Tente adivinhar o número entre 1 e 100.");
        System.out.println("Você tem " + maxTentativas + " tentativas.\n");

        do {
            System.out.print("Digite o seu palpite: ");
            palpite = scanner.nextInt();
            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("Tente um número maior.");
            } else if (palpite > numeroSecreto) {
                System.out.println("Tente um número menor.");
            } else {
                acertou = true;
                System.out.println("\nParabéns! Você acertou em " + tentativas + " tentativas!");
            }
        } while (palpite != numeroSecreto && tentativas < maxTentativas);


        System.out.println("\n=== RESULTADO ===");
        if (acertou && tentativas < 5) {
            System.out.println("Excelente! Você é um mestre da adivinhação!");
        } else if (acertou && tentativas < 10) {
            System.out.println("Bom trabalho! Você tem um bom instinto para adivinhar.");
        } else if (!acertou) {
            System.out.println("Suas tentativas acabaram! O número secreto era: " + numeroSecreto);
            System.out.println("Tente novamente na próxima partida!");
        }
    }
}