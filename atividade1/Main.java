/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade1;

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
         int[] A = { 2, 4, 6, 8, 10,  12, 14,  16, 18, 20};        
       int[] B = new int[10];
       for (int i = 0; i <  10; i++) {
            B[i] = A[i] * i;
             }
          System.out.println (" Vetor A: ");
           for (int i = 0; i < 10; i++)   {
              System.out.println(A[i]);
             }
              System.out.println("Vetor B: ");
             for (int i =  0; i < 10; i++) {
              System.out.println(B[i]);
             }
             }
            }



