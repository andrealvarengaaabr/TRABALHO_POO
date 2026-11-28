/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade4;

/**
 *
 * @author André P. Alvarenga
 */
        public class Atividade4 {

    /**
     * @param args the command line arguments
     */
             public static void main(String[] args) {
        // TODO code application logic here
    
                    int[] A = { 2, 7, 8, 11, 14,  17, 22, 24, 26, 30} ;
                     int pares = 0;
           int impares = 0;
           for ( int i = 0; i <   A.length;  i++) {
            if (A[i] % 2 ==  0) {
                pares++ ;
              } else {
                impares++;
            }
             }

          double percentualPares = (pares * 100.0) / A.length;
          double percentualImpares = (impares * 100.0) / A.length;
          System.out.printf("Percentual de pares: %.2f%%%n", percentualPares);
        System.out.printf("Percentual de impares: %.2f%%%n", percentualImpares);
               }
         }

