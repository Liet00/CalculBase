public class Calculadora {
    public Numero calcular(Operacion op, Numero a, Numero b, int baseResultado) {
        return op.ejecutar(a, b, baseResultado);
    }
}
