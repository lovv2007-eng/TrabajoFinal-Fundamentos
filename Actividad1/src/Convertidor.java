import java.util.ArrayDeque;
import java.util.Deque;

public class Convertidor {

    //Valores que utilizaran nuestros metodos y devolvera en el main
    private String Postfija;
    private int Resultado;

    public Convertidor(String infija) { //constructor de los mensajes que despues apareceran en el main
        Postfija = Convertir(infija);
        Resultado = Evaluar(Postfija);
    }

    public int getResultado() {
        return Resultado;
    }

    public String getPostfija() {
        return Postfija;
    }

    public static int Prioridad(char operador) { //Metodo para clasificar y diferenciar el orden de prioridad de los operandos
        if (operador == '*' || operador == '/') {
            return 2;
        } else if (operador == '+' || operador == '-') {
            return 1;
        }
        return 0;
    }

    public static String Convertir(String Infija) { //Metodo para convertir la expresion de infija a postfija
        String Postfija = "";
        Deque<Character> Pila = new ArrayDeque<>();
        int i = 0;

        while (i < Infija.length()) {
            char caracter = Infija.charAt(i); //recorre cada elemento uno por uno de la expresion
            if (Character.isDigit(caracter)) { //verifica que es un numero
                Postfija += caracter;
            } else if (caracter == '(') { //verifica si es un parentesis de apertura
                Pila.push(caracter);
            } else if (caracter == '+' || caracter == '-' ||
                    caracter == '*' || caracter == '/') { //verifica si es un operador
                while (!Pila.isEmpty() && Pila.peek() != '(' &&
                        Prioridad(Pila.peek()) >= Prioridad(caracter)) {
                    char operador = Pila.pop();
                    Postfija += operador;
                }
                Pila.push(caracter);
            } else if (caracter == ')') { //verifica si es un parentesis de cierre
                while (!Pila.isEmpty() && Pila.peek() != '(') {
                    Postfija += Pila.pop();
                }
                if (Pila.isEmpty()) { //En caso de que exista un parentesis de cierre pero no uno de apertura
                    throw new IllegalArgumentException(
                            "Hay un parentesis de cierre sin apertura."
                    );
                }
                Pila.pop();
            }
            i++;
        }
        while (!Pila.isEmpty()) {
            if (Pila.peek() == '(') { // En caso de que haya un parentesis de apertura pero no uno de cierre
                throw new IllegalArgumentException(
                        "Hay parentesis sin cerrar."
                );
            }
            Postfija += Pila.pop();
        }
        return Postfija; //Devuelve la expresion infija a Postfija
    }

    public static int Evaluar(String Postfija) { //Metodo para evaluar la expresion postfija

            Deque<Integer> Pila2 = new ArrayDeque<>();
            int i = 0;

            while (i < Postfija.length()) {
                char caracter = Postfija.charAt(i); //recorre cada uno de los terminos uno por uno
                if (Character.isDigit(caracter)) { //verifica que sea un numero
                    Pila2.push(Character.getNumericValue(caracter)); //guarda ese numero en la pila
                } else if (caracter == '+' || caracter == '-' ||
                        caracter == '*' || caracter == '/') { //cuando hay un operador
                    int num2 = Pila2.pop();
                    int num1 = Pila2.pop();
                    int resultado = 0;

                    //Los siguientes IF se encargan de hacer la operacion correspondiente dependiendo del signo
                    //a su vez que retira los dos primeros numeros de la pila para usarlos
                    if (caracter == '+') {
                        resultado = num1 + num2;
                    } else if (caracter == '-') {
                        resultado = num1 - num2;
                    } else if (caracter == '*') {
                        resultado = num1 * num2;
                    } else if (caracter == '/') {
                        if (num2 == 0) { //En caso de que haya una division entre 0, devuelve un error
                            throw new ArithmeticException("No se puede dividir entre cero.");
                        }
                        resultado = num1 / num2;
                    }
                    Pila2.push(resultado); //agrega el resultado final a la pila
                }
                i++;
            }
            return Pila2.pop(); //devuelve el resultado
        }
    }