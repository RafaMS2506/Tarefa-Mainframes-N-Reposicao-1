package org.example;

import java.util.Scanner;
import java.util.Locale;

public class agricultor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // reconhecer . ao invés de ,

        if (sc.hasNextInt()) {
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {
                double t = sc.nextDouble();
                double u = sc.nextDouble();
                int p = sc.nextInt();

                if (p == 1) {
                    System.out.println("NAO REGAR");
                }
                else {
                    if (t > 30.0 && u < 50.0) {
                        System.out.println("REGAR");
                    }
                    else {
                        System.out.println("NAO REGAR");
                    }
                }
            }
        }

        sc.close();
    }
}