import java.util.Scanner;

public class Atividade04_1066 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contadorPar = 0;
        int contadorImpar = 0;
        int contadorNegativo = 0;
        int contadorPositivo = 0;

        

        for(int i = 0; i < 5; i++){
            int numero = sc.nextInt();

            if (numero % 2 == 0){
                contadorPar++;

                // Tenta fazer mais para entender melhor
            } if (numero % 2 != 0   ){
                contadorImpar++;
            }if (numero < 0){
                contadorNegativo++;
            } if (numero > 0 ) {
                contadorPositivo++;
            }

        }System.out.println(contadorPar + " valor(es) par(es)");
        System.out.println(contadorImpar + " valor(es) impar(es)");
        System.out.println(contadorPositivo + " valor(es) positivo(s)");
        System.out.println(contadorNegativo + " valor(es) negativo(s)");
        
    }
}