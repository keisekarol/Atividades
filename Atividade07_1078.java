import java.util.Scanner;

public class Atividade07_1078 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++){
            int mult = i*n;
            System.out.println(i + " X " + n + " = " + mult);
        }
    }
}