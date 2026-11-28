/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
  package atividade7;
   import java.util.Arrays;
  import java.util.Scanner;
/**
 *
 * @author André P. Alvarenga
 */
            public class Atividade7 {

    /**
     * @param args the command line arguments
     */
            public static void main(String[] args) {
        // TODO code application logic here
               Scanner scanner =  new Scanner(System.in);
             final int TAMANHO = 10;
           int[] valores  =  new int[TAMANHO];
         for (int i = 0; i < TAMANHO; i++) {
            System.out.print("Digite o " + (i + 1) + "o valor inteiro:  ");
            valores[i] = scanner.nextInt();
          }
             Arrays.sort(valores);
         System.out.println( " Valores em ordem crescente ");
               for (int i = 0;  i < valores.length; i++) {
            System.out.println("   Posicao "  + (i + 1) + ": " +   valores[i]);
        }
                    scanner.close();
                          }
                            }



