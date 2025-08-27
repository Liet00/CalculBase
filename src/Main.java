import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora cal = new Calculadora();

        System.out.println("=== Calculadora de Cualquier Base ===");

        System.out.print("Ingrese el primer número: ");
        String valor1 = sc.nextLine();
        System.out.print("Base del primer número: ");
        int base1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Ingrese el segundo número: ");
        String valor2 = sc.nextLine();
        System.out.print("Base del segundo número: ");
        int base2 = sc.nextInt();
        sc.nextLine();

        Numero n1 = new Numero(valor1, base1);
        Numero n2 = new Numero(valor2, base2);

        System.out.println("Seleccione operación (+, -, *, /): ");
        String opSimbolo = sc.nextLine();

    Operacion op;

if (opSimbolo.equals("+")) {
    op = new Suma();
} else if (opSimbolo.equals("-")) {
    op = new Resta();
} else if (opSimbolo.equals("*")) {
    op = new Multiplicacion();
} else if (opSimbolo.equals("/")) {
    op = new Division();
} else {
    throw new IllegalArgumentException("Operación no válida");
}


        System.out.print("Base del resultado: ");
        int baseResultado = sc.nextInt();
        sc.nextLine();

        Numero resultado = cal.calcular(op, n1, n2, baseResultado);

        System.out.println("Resultado: " + resultado);

        sc.close();
    }
}
