package Aluno;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();

        System.out.println("============SISTEMA DE CÁLCULO MÉDIA PONDERADA===========");
        System.out.println();

        System.out.print("Entre com o nome do Aluno: ");
        String nome = sc.nextLine();
        System.out.println("Entre com as trêz notas do aluno.");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        System.out.println();

        Aluno a1 = new Aluno(nome,n1,n2,n3);
        System.out.println("============DADOS DO ALUNO=========");
        System.out.println();
        
        double notaFinal = a1.mediaPonderada(30,35,35)*10;

        if (notaFinal >= 6){
            System.out.println("Aprovado");
        }else{
            System.out.println("Reprovado");
            double falta = 60.0 - notaFinal;
            System.out.printf("Faltam %.2f Pontos ",falta);
        }
        System.out.println(a1.toString());
        

    }

  
    }
 


