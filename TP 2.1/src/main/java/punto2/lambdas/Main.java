package punto2.lambdas;

/*
Escriba una clase Main para poder llamar al metodo AprendiendoLambdas#unMetodo(C c) de la siguiente forma:
 */

public class Main {
    public static void main(String[] args) {
        AprendiendoLambdas a = new AprendiendoLambdas();

        // a. Utilizando un lambda dado que imprima true si el largo del String es par, false en caso contrario.
        a.unMetodo((variable)-> variable.length() % 2 == 0);

        // b. Utilizando un lambda dado que imprima true si el String empieza con “a” minúscula, false en caso contrario.
        a.unMetodo((variable) -> variable.startsWith("a"));
    }
}
