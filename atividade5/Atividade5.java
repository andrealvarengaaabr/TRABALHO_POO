/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade5;

/**
 *
 * @author André P. Alvarenga
 */
        import java.util.Locale;
            import java.util.Scanner;
          public class Atividade5 {

    /**
     * @param args the command line arguments
     */
             public static void main(String[] args) {
                    try ( // TODO code application logic here
                         Scanner scanner = new Scanner(System.in)) {
                    scanner.useLocale(Locale.US);
                final int TOTAL_ALUNOS = 10;
                    double[] Nota1 = new double[TOTAL_ALUNOS];
                     double[] Nota2 = new double[TOTAL_ALUNOS];
             double[] Result = new double[TOTAL_ALUNOS];
                        for (int i = 0; i < TOTAL_ALUNOS; i++) {
                  System.out.println("Aluno " + (i + 1) + ":");
                        System.out.print("  Digite a Nota 1: ");
                    Nota1[i] =   scanner.nextDouble();
                System.out.print("Digite a Nota 2: ");
                          Nota2[i] = scanner.nextDouble();
                Result[i] = (Nota1[i] + Nota2[i]) / 2.0;
            }
                System.out.println("--- Resultados ---");
            for (int i = 0; i < TOTAL_ALUNOS; i++) {
                String situacao     = (Result[i] >= 7.0) ? "aprovado" : "reprovado";
                System.out.printf(" Aluno %d  | Nota 1: %.2f | Nota 2  : %.2f | Media: %.2f | Situacao: %s%n",
                        (i + 1),    Nota1[i], Nota2[i], Result[i], situacao);
             }
          }
            }
                