package com.mycompany.calculatorproject;


import java.util.Scanner;

public class Calculatorproject {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        boolean continuer = true;

        System.out.println("=== Bienvenue dans la Calculatrice ===");

        while (continuer) {
            System.out.println("\n--------------------------------------");
            System.out.print("Entrer le premier nombre : ");
            double a = scanner.nextDouble();

            System.out.print("Entrer le 2eme nombre : ");
            double b = scanner.nextDouble();

            System.out.println("\nChoisissez une operation :");
            System.out.println("1 - Addition");
            System.out.println("2 - Soustraction");
            System.out.println("3 - Multiplication");
            System.out.println("4 - Division");

            System.out.print("Votre choix : ");
            int choix = scanner.nextInt();

            System.out.println("\n--- Résultat -o--");
            switch (choix) {
                case 1 -> System.out.printf("%.2f + %.2f = %.2f%n", a, b, calculator.add(a, b));
                case 2 -> System.out.printf("%.2f - %.2f = %.2f%n", a, b, calculator.sub(a, b));
                case 3 -> System.out.printf("%.2f * %.2f = %.2f%n", a, b, calculator.mul(a, b));
                case 4 -> {
                    try {
                        System.out.printf("%.2f / %.2f = %.2f%n", a, b, calculator.div(a, b));
                    } catch (ArithmeticException e) {
                        System.out.println(e.getMessage());
                    }
                }
                default -> System.out.println("Choix invalide !");
            }

            // Demander si l'utilisateur veut continuer
            System.out.print("\nVoulez-vous faire un autre calcul ? (O/N) : ");
            String reponse = scanner.next().trim().toUpperCase();
            if (reponse.equals("N")) {
                continuer = false;
                System.out.println("Au revoir !");
            }
        }

        scanner.close();
        System.out.println("\n=== Fin du programme ===");
    }
}
