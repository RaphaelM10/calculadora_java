import java.util.Scanner;
public class Rescalculadora {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        Calculadora n1 = new Calculadora();
        Calculadora n2 = new Calculadora();
        Calculadora res = new Calculadora();
        String opc="S";

    while(opc.equals("s") || opc.equals("S")){

   
        System.out.printf("%nDigite o valor 1: ");
        n1.setValor(scan.nextInt());
        System.out.printf("%nDigite o valor 2: ");
        n2.setValor(scan.nextInt());
        res.setValor(n1.getValor() + n2.getValor());
        System.out.printf("%nA soma de %d + %d é igual a: %d",n1.getValor(),n2.getValor(),res.getValor());

        System.out.printf("%nDeseja somar outro valor? Digite 'S' para continar.%n" );
        opc=scan.next();
        System.out.printf("%n%n");
        }
    }
}
