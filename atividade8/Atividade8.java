/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade8;

    import java.util.Locale;
     import java.util.Scanner;
/**
 *
 * @author André P. Alvarenga
 */
        public class Atividade8 {

    /**
     * @param args the command line arguments
     */
         public static void main(String[] args) {
        // TODO code application logic here
                  Scanner scanner = new Scanner(System.in);
            scanner.useLocale(Locale.US);
              final int LINHAS = 2;
               final int COLUNAS = 5;
                double[][] matriz = new double[LINHAS][COLUNAS];

                     for (int i = 0; i < LINHAS; i++) {
                       for (int j = 0; j < COLUNAS; j++) {
                    System.out.print("Digite o valor para linha " + (i + 1) + ", coluna " + (j + 1) + ": ");
                matriz[i][j] = scanner.nextDouble();
            }
                }

                  System.out.println("\n--- Matriz 2x5 ---");
                            for (int i = 0; i < LINHAS; i++) {
                         for (int j = 0; j < COLUNAS; j++) {
                    System.out.printf("%.2f\t", matriz[i][j]);
                     }
                            System.out.println();
                                             }   

                                    scanner.close();
                                                 }
                                                    }



