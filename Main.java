import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        
              int contador = 0;
              double soma = 0;
              double media = 0;
                for (int i = 0; i < 6 ;i ++){
                   double numero = sc.nextDouble();
                 if (numero >0){
                   contador++; 
                    soma+=numero;
                 }
                 media = soma/contador;
                 
    }System.out.println("valores positivos " + contador);
    System.out.println(media);
  }
}