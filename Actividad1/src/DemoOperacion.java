import java.util.Scanner;
public class DemoOperacion {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("--Convertidor de expresiones infijas a postfijas--");
        System.out.println("Escriba a continuacion la expresion infija que desee pasar a postfija:");
        String Infija = teclado.nextLine();

        try { //Se utiliza un try and catch para evitar que el programa se acabe precipitadamente por posibles
              //de escritura en la expresion que nos ponga el cliente

            Convertidor conversion = new Convertidor(Infija);

            System.out.println("La nueva expresion en Postfija quedo: ");
            System.out.println(conversion.getPostfija());

            System.out.println("El resultado de la operacion es: ");
            System.out.println(conversion.getResultado());

        }
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}