/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade2;

/**
 *
 * @author André P. Alvarenga
 */
           public class Main {

    /**
     * @param args the command line arguments
     */
            public static void main(String[] args) {
        // TODO code application logic here
        
                 int[]  A = {1 , 3, 5,  7, 9, 11, 13, 15 , 17, 19};
               int[] B  = {2,  4, 6, 8, 10, 12, 16,  18,  20 , 22 } ;
                  int[] C =  new int[10];
                     for (int i = 0; i <  10;  i++) {
               C[i] = A[i] +  B[i];
                     }
                   System.out.println(" Vetor A : ");
                      for (int i = 0; i < 10; i++ ) {
                 System.out.println(A[i]);
               }
                  System.out.println("  Vetor B: ");
                   for (int i = 0;  i < 10; i++) {
                System.out.println(B[i]);
                   }
                System.out.println( " Vetor C ( soma A entre B): ");
                for (int i = 0;  i < 10; i++) {
                 System.out.println(C[i] );
                 }
                         }
            
                            }

