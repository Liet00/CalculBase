public class Multiplicacion extends Operacion {
    @Override
    public Numero ejecutar(Numero a, Numero b, int baseResultado) {
        int resultado = a.aDecimal() * b.aDecimal();
        return Numero.desdeDecimal(resultado, baseResultado);
    }
}
