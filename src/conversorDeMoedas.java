import java.util.Scanner;
import java.util.Locale;

public class conversorDeMoedas {

    static void main(String[] args) {

        Scanner leia = new Scanner(System.in);
        leia.useLocale(Locale.US);

        double R,D,C;

        C = 1;
        while (C < 4){
            System.out.println(" Qual o valor em R$?: ");
            R = leia.nextDouble();
            D = R/5.26;
            System.out.println(" O valor convertido em US$: ");
            System.out.printf(" D: %5.2f%n ", D);
            C = C + 1;



        }
    }
}
