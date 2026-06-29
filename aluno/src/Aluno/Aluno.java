
package Aluno;

public class Aluno {
 private String nome;
 private double n1,n2,n3;
 public Aluno(String nome, double n1, double n2, double n3) {
    this.nome = nome;
    this.n1 = n1;
    this.n2 = n2;
    this.n3 = n3;
 }
 public String getNome() {
    return nome;
 }
 public double getM1() {
    return n1;
 }
 public double getN2() {
    return n2;
 }
 public double getN3() {
    return n3;
 }
 public double mediaPonderada(double ps1, double ps2,double ps3){
    double somaDosPesos = ps1 + ps2 + ps3;
    return (n1 * ps1 + n2 * ps2 + n3 * ps3)/ somaDosPesos;
 }
 public String toString(){
    double notaFinal = mediaPonderada(30,35,35);
   String resultado;
   if(notaFinal >= 6){
      resultado = "Aprovado";
   }else{
      resultado = "Reprovado\nFaltam "+String.format("%.2f", (6.0 - notaFinal));
                  
   }
   return "Nome: "+nome+
          "\nMédia Final: "+String.format("%.2f",notaFinal)+
          "\nSituação: "+resultado;
 }


    
 
        
         }
    
//Crie um programa para calcular a média ponderada de um aluno.
//O programa deve coletar o nome do aluno juntamente com as três notas
//Após na media ponderada definimos o peso em 30,35 e 35.

    




