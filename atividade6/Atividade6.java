/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
        package atividade6;
        import java.util.Scanner;
/**
 *
 * @author André P. Alvarenga
 */
       public class Atividade6 {

    /**
     * @param args the command line arguments
     */
        public static void main(String[] args) {
        // TODO code application logic here
          Scanner scanner = new Scanner(System.in);
           final int  TAMANHO = 6;
        int[] A = new  int[TAMANHO];
         int[] B = new int[TAMANHO];
         for (int i = 0; i < TAMANHO; i++) {
              System.out.print(" Digite o " + (i + 1) + "o numero inteiro para A : ");
               A[i] = scanner.nextInt();
                if (A[i] % 2 == 0) {
                   B[i] = 1;
                  } else {
                      B[i]  = 0;
                  }
                     }
              System.out.println("\n--- Vetores A e B ---");
             for (int i = 0; i < TAMANHO; i++) {
                 System.out.println("Posicao " + i + " -> A[" + i + "] = " + A[i] + " | B[" + i + "] = " + B[i]);
                     }
                       scanner.close();
                                }
                                    }


