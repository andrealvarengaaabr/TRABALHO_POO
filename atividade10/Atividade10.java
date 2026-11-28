/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
           package atividade10;
            import java.util.Scanner;
/**
 *
 * @author André P. Alvarenga
 */
         public class Atividade10 {

    /**
     * @param args the command line arguments
     */
                 public static void main(String[] args) {
        // TODO code application logic here
              Scanner scanner =  new Scanner( System.in);
           final int LINHAS  = 3;
            final int COLUNAS = 3;
           int[][] M = new int[LINHAS] [COLUNAS];
             int pares = 0 ;
             int impares  = 0;
        for (int i = 0 ; i < LINHAS; i++ ) {
            for (int j = 0; j < COLUNAS; j++) {
                  System.out.print(" Digite o  valor inteiro para linha " + (i + 1)  + ", coluna "   + (j + 1) + ": ");
                   M[i][j] = scanner.nextInt();
                  if (M[i] [j] % 2   == 0) {
                    pares++;
                    } else {
                        impares++;
                 }
                 }
                         }
            System.out.println("Matriz M (3x3) ");
              for (int i = 0; i < LINHAS; i++) {
            for (int j = 0; j < COLUNAS; j++) {
                System.out.print(M[i][j] + "\t");
               }
              System.out.println();
                 }
                   System.out.println("\nQuantidade de numeros pares: " + pares);
              System.out.println("Quantidade de   numeros impares: " +  impares); 
                 scanner.close();
                     }
                }