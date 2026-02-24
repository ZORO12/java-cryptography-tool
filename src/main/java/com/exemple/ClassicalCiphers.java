package com.exemple;
import java.util.Scanner;

public class ClassicalCiphers {

    // ==========================
    // Inverse modulaire
    // ==========================
    public static int modInverse(int key) {
        for (int i = 1; i < 26; i++) {
            if ((key * i) % 26 == 1) {
                return i;
            }
        }
        return -1;
    }

    // ==========================
    // 1️⃣ Chiffrement César
    // ==========================
    public static String caesarEncrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + key) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String caesarDecrypt(String text, int key) {
        return caesarEncrypt(text, 26 - key);
    }

    // ==========================
    // 2️⃣ Chiffrement Multiplicatif
    // ==========================
    public static String multiplicativeEncrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int x = c - base;
                result.append((char) (((x * key) % 26) + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String multiplicativeDecrypt(String text, int key) {
        int inverse = modInverse(key);
        if (inverse == -1) return "Clé invalide !";

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int x = c - base;
                result.append((char) (((x * inverse) % 26) + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // ==========================
    // 3️⃣ Chiffrement Affine
    // ==========================
    public static String affineEncrypt(String text, int a, int b) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int x = c - base;
                result.append((char) (((a * x + b) % 26) + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static String affineDecrypt(String text, int a, int b) {
        int inverse = modInverse(a);
        if (inverse == -1) return "Clé invalide !";

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                int y = c - base;
                result.append((char) ((inverse * (y - b + 26)) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    // ==========================
    // MAIN
    // ==========================
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== Classical Cipher Program =====");
        System.out.println("1 - Caesar Cipher");
        System.out.println("2 - Multiplicative Cipher");
        System.out.println("3 - Affine Cipher");
        System.out.print("Choisissez la méthode : ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Entrez votre message : ");
        String message = scanner.nextLine();

        System.out.print("1 - Crypter | 2 - Décrypter : ");
        int mode = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.print("Entrez la clé : ");
                int keyC = scanner.nextInt();
                if (mode == 1)
                    System.out.println("Résultat : " + caesarEncrypt(message, keyC));
                else
                    System.out.println("Résultat : " + caesarDecrypt(message, keyC));
                break;

            case 2:
                System.out.print("Entrez la clé (première avec 26) : ");
                int keyM = scanner.nextInt();
                if (mode == 1)
                    System.out.println("Résultat : " + multiplicativeEncrypt(message, keyM));
                else
                    System.out.println("Résultat : " + multiplicativeDecrypt(message, keyM));
                break;

            case 3:
                System.out.print("Entrez la clé a (première avec 26) : ");
                int a = scanner.nextInt();
                System.out.print("Entrez la clé b : ");
                int b = scanner.nextInt();
                if (mode == 1)
                    System.out.println("Résultat : " + affineEncrypt(message, a, b));
                else
                    System.out.println("Résultat : " + affineDecrypt(message, a, b));
                break;

            default:
                System.out.println("Choix invalide !");
        }

        scanner.close();
    }
}