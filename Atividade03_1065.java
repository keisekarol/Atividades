import java.util.Scanner;

public class Atividade03_1065 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;

        

        for(int i = 0; i < 5; i++){
            int numero = sc.nextInt();
            if (numero % 2 == 0){
                contador++;
            }

        }System.out.println(contador + " valores pares");
    }
}
