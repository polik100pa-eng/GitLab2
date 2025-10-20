package org.example;

import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите температуру в Цельсиях: ");
        double c = sc.nextDouble();
        double f = c * 9/5 + 32;
        System.out.println("Температура в Фаренгейтах: " + f);
    }
}
