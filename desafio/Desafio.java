/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
   package desafio;
     import java.util.Scanner;
/**
 *
 * @author André P. Alvarenga
 */
       public class Desafio {

    /**
     * @param args the command line arguments
     */
     public static void main(String[] args) {
        // TODO code application logic here
    Scanner entrada = new Scanner(System.in);
         char[] [] tabuleiro  = new char [3] [3];
                     int linha, coluna ;
               int jogador = 1;
             int jogadas = 0;
                 boolean   venceu = false;
             for (int i = 0; i < 3; i++ ) {
                    for (int j = 0 ; j < 3; j++) {
                    tabuleiro[i] [j] = ' ';
               }
                 }
              while (  jogadas <  9 && ! venceu) {
                    System.out.println("JOGO DA VELHA");
                   System.out.println("-------------   "); 
                    for (int i = 0; i < 3; i++ ) 
                    {
                       for (int j = 0; j  < 3; j++) {
                        System.out.print(" " + tabuleiro [i][j] + " ");
                             if (j < 2) {
                            System.out.print("|");
                                }
                                 }
                             System.out.println();
                                  if (i <  2) {
                    System.out.println("--------------");
                              }
                           }
               char simbolo;
                  if (jogador == 1) {
                simbolo = 'X';
                   }     else {
                     simbolo = 'O';
                }
                System.out.println(" Jogador " + jogador +  " (" + simbolo + ")" ) ;
            System.out.print( "  Digite a linha (  1 a 3): " );
             linha = entrada.nextInt();
                System.out.print("  Digite a coluna (1 a 3): ");
               coluna = entrada.nextInt();
                   if (linha <  1 || linha > 3 ||
                coluna < 1 || coluna >  3) {
                System.out.println(" Posicao invalida. Tente novamente. ");
                       } 
                   else if (tabuleiro[linha - 1][coluna - 1] != ' ') {
                System.out.println(" Essa posicao ja foi usado! ");
                } 
                   else  
                   {
                   tabuleiro[ linha - 1 ][coluna - 1] =   simbolo ;
                jogadas++;
                     for (int  i = 0; i < 3;  i++)    {
                      if (tabuleiro[i][0] ==   simbolo &&
                            tabuleiro[i][1] ==  simbolo &&
                          tabuleiro[i][2] ==    simbolo) {
                         venceu = true;
                                 }
                                    if (tabuleiro[0][i] == simbolo &&
                                     tabuleiro[1][i] == simbolo &&
                                       tabuleiro[2][i] == simbolo) {
                                            venceu = true;
                                                     }
                                                 }
                      if (tabuleiro [0][0] == simbolo  &&
                        tabuleiro[1][1] ==  simbolo &&
                     tabuleiro[2] [2]  == simbolo) {
                    venceu  = true;
                           }
                       if (tabuleiro [0][2] ==  simbolo &&
                       tabuleiro[1]   [1] ==  simbolo   &&
                            tabuleiro [2][0] ==  simbolo) {
                        venceu = true;
                                }
                            if (venceu) {
                               System.out.println(" Jogador " + jogador +   " venceu!" );
                      } else if (jogadas ==  9) {
                    System.out.println("jogo terminou em velha! ");
                                 } else {
                                    if (jogador == 1 ) {
                         jogador = 2;
                                             } else {    
                        jogador = 1;
                                          }
                                                }}
                                                 }
               System.out.println("TABULEIRO FINAL: ");
                       for (int i = 0; i < 3; i++) {
                            for (int j = 0; j < 3; j++) {
                                    System.out.print(" " + tabuleiro[i][j] + " ");
                     if (j < 2) {
                                     System.out.print("|");
                 }
            }
            System.out.println()    ;
            if (i < 2) {
                System.out.println("---   --- ---");
            }
            }
                if (venceu) {
            System.out.println("\nVencedor: Jogador " + jogador);
                            } else {
                                 System.out.println("\nResultado: velha!");
                                  }
           entrada.close();
            }
                }






