
//Giuseppe Melloni Vieira
//RA:231024266


import java.util.*;
import javafx.scene.chart.PieChart.Data;
import java.lang.reflect.Array;
import java.io.*;
import java.math.*;
import java.util.Scanner;


/* public class exercise1
{
    public static void main (String[] args)
    {
        Scanner num1 = new Scanner(System.in);
        Scanner num2 = new Scanner(System.in);
        Scanner num3 = new Scanner(System.in);
        System.out.println("Digite três números: ");
        float n1 = num1.nextInt();
        float n2 = num2.nextInt();
        float n3 = num3.nextInt();
        double equa1 = - n2 + Math.sqrt(n2 * n2 - 4 * n1 * n3);
        double equa2 = - n2 - Math.sqrt(n2 * n2 - 4 * n1 * n3);
        float equa3 = n1 * 2;

        if (n1 == 0) {
            System.out.println("Não é uma equação de segundo grau.");
        } else if (n2 * n2 - 4 * n1 * n3 < 0) {
            System.out.println("Não existe raiz real.");
        } else {
            System.out.println("As raízes da equação são: " + equa1 / equa3 + " e " + equa2 / equa3);
        }

    }

} */



/*public class exercise2 
{
  public static int fibonacci(int n)
    {
        if (n == 0)
        {
            return 0;
        }else if (n == 1)
        {
            return 1;
        }else 
        {
            int res = fibonacci(n - 1) + fibonacci(n - 2);
            return res;
        }
    }

    public static void main(String[] args) 
    {
               
        Scanner num = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int n = num.nextInt();
        int res = fibonacci(n);
        System.out.println("O resultado é: " + res);
    }
}*/ 


/* public class exercise3
{
    public static void main(String[] args)
    {
        Scanner num = new Scanner(System.in);
        System.out.println("Digite o tamanho do vetor: ");
        int n = num.nextInt();
        int[] vetor = new int[n];

        for (int i = 0; i < n; i++)
        {
            System.out.println("Digite o valor da posição " + i + ": ");
            vetor[i] = num.nextInt();
        }

        Arrays.sort(vetor);
        System.out.println("O vetor ordenado:" + Arrays.toString(vetor));
    }
    
} */

/* public class exercise4 
{   
    public static int[][] Matriz1()
    {
        Scanner matriz1 = new Scanner(System.in);
        System.out.println("Digite o número de linhas da primeira matriz: ");
        int n1 = matriz1.nextInt(); 
        System.out.println("Digite o número de colunas da primeira matriz: ");
        int n2 = matriz1.nextInt();
        int [][] matriz = new int[n1][n2]; 

        for (int i = 0 ; i < n1; i++)
        {
            for (int j = 0; j < n2; j++)
            {
                System.out.println("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = matriz1.nextInt();
            }
        }

        System.out.println("A matriz digitada é: ");
        for (int i = 0 ; i < n1; i++)
        {
            for (int j = 0; j < n2; j++)
            {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        return matriz;
    }
    
    public static int[][] Matriz2()
    {
        Scanner matriz2 = new Scanner(System.in);
        System.out.println("Digite o número de linhas da segunda matriz: ");
        int n1 = matriz2.nextInt(); 
        System.out.println("Digite o número de colunas da segunda matriz: ");
        int n2 = matriz2.nextInt();
        int [][] matriz = new int[n1][n2]; 

        for (int i = 0 ; i < n1; i++)
        {
            for (int j = 0; j < n2; j++)
            {
                System.out.println("Digite o valor da posição [" + i + "][" + j + "]: ");
                matriz[i][j] = matriz2.nextInt();
            }
        }

        System.out.println("A matriz digitada é: ");
        for (int i = 0 ; i < n1; i++)
        {
            for (int j = 0; j < n2; j++)
            {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        return matriz;
    }

    public static void main(String[] args) 
    {
        int[][] matrizUm = Matriz1();
        int[][] matrizDois = Matriz2();

        if (matrizUm.length != matrizDois.length || matrizUm[0].length != matrizDois[0].length) {
            System.out.println("As matrizes devem ter o mesmo tamanho para serem somadas.");
            return;
        }

        int[][] soma = new int[matrizUm.length][matrizUm[0].length];

        for (int i = 0; i < matrizUm.length; i++) {
            for (int j = 0; j < matrizUm[0].length; j++) {
                soma[i][j] = matrizUm[i][j] + matrizDois[i][j];
            }
        }

        System.out.println("A soma das matrizes é: ");
        for (int i = 0; i < soma.length; i++) {
            for (int j = 0; j < soma[0].length; j++) {
                System.out.print(soma[i][j] + " ");
            }
            System.out.println();
        }
    }
} */


class Pessoa {
    String Nome;
    int DataDeNascimento;
    int RG;
    String Endereco;
    int Telefone;
}

class Aluno extends Pessoa {
    int RA;
    float CR;

    void cadastrarAluno(Scanner scanner) { 
        System.out.print("Digite o nome do aluno: ");
        Nome = scanner.nextLine();
        
        System.out.print("Digite a data de nascimento do aluno: ");
        DataDeNascimento = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Digite o RG do aluno: ");
        RG = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Digite o endereço do aluno: ");
        Endereco = scanner.nextLine();
        
        System.out.print("Digite o telefone do aluno: ");
        Telefone = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Digite o RA do aluno: ");
        RA = scanner.nextInt();
        
        System.out.print("Digite o CR do aluno: ");
        CR = scanner.nextFloat();
        scanner.nextLine();
    }
}

public class exercise5 {
    public static void main(String[] args) {
        Aluno[] vetor = new Aluno[100];
        Scanner scanner = new Scanner(System.in); 
        
        System.out.println("Essa pessoa é um aluno? (S/N)");
        String al = scanner.nextLine();
        
        if (al.equalsIgnoreCase("S")) { 
            System.out.println("Gostaria de cadastrar um aluno? (S/N)");
            String res = scanner.nextLine();
            
            if (res.equalsIgnoreCase("S")) { 
                for (int i = 0; i < vetor.length; i++) {
                    Aluno aluno = new Aluno();
                    aluno.cadastrarAluno(scanner); 
                    vetor[i] = aluno;
                    break; 
                }
            } else {

            }
        }
        scanner.close(); 
    }
}
