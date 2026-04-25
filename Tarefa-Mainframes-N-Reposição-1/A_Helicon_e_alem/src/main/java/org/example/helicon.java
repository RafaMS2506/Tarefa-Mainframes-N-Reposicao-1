package org.example;

import java.util.Scanner;

public class helicon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        long maiorSomaGlobal = Long.MIN_VALUE;

        for (int k = 1; k <= n / 2; k++) {

            for (int i = 0; i < k; i++) {
                long somaAtual = 0;
                long melhorSomaDesteSalto = Long.MIN_VALUE;

                for (int j = i; j < n; j += k) {
                    somaAtual += a[j];

                    if (somaAtual > melhorSomaDesteSalto) {
                        melhorSomaDesteSalto = somaAtual;
                    }
                    if (somaAtual < 0) {
                        somaAtual = 0;
                    }
                }

                if (melhorSomaDesteSalto > maiorSomaGlobal) {
                    maiorSomaGlobal = melhorSomaDesteSalto;
                }
            }
        }

        System.out.println(maiorSomaGlobal);
        sc.close();
    }
}