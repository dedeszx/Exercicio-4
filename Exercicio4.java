    //Davi Augusto Domingos da silva Alves
    //RA 1261944157
    import java.util.Scanner;
    public class Exercicio4 {
    public static void main(String []agrs){
        //Declarando as variáveis
        int salario ;
        float reajuste ;
        Scanner entrada = new Scanner(System.in);
        System.out.println("Programa para Ler valor do salário e reajustar em 7%");
        System.out.println("Digite o valor do salário : ");
        salario = entrada.nextInt();
        reajuste = salario*1.07f ;
        System.out.println();
        System.out.println("O reajuste do salário foi de " + salario + " para " + reajuste);

    }
}   