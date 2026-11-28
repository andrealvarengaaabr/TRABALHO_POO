/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
     package atividade9;
       import java.util.Random;
/**
 *
 * @author André P. Alvarenga
 */
        public class Atividade9 {

    /**
     * @param args the command line arguments
     */
          public static void main(String[] args) {
        // TODO code application logic here
           Random random = new  Random();
          final int LINHAS = 4;
         final int COLUNAS =  4;
           int[][] M = new int[LINHAS]  [COLUNAS];
          int maior =  -1 ;
           int linhaMaior = 0;
           int colunaMaior = 0;
            System.out.println( " Matriz M     (4x4) ");
              for (int i = 0; i < LINHAS; i++) {
            for (int j = 0;  j < COLUNAS;     j++) {
                M[i][j] = random.nextInt(10);
                  System.out.print(M[i][j]  + "\t");
                if (M[i][j] > maior) {
                        maior = M[i][j];
                        linhaMaior = i;
                        colunaMaior = j;
                }
            }
            System.out.println();
        }
              System.out.println("\nMaior numero: "  +    maior);
              System.out.println("Posicao   : (" + linhaMaior  + ", " + colunaMaior + ")");
             System.out.println(" Posicao: linha " + (linhaMaior + 1) + ", coluna " + (colunaMaior + 1 ) );
              }
           }



