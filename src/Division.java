public class Division extends Operacion {
    @Override
    public Numero ejecutar(Numero a, Numero b, int baseResultado) {
        if (b.aDecimal() == 0) {
            throw new ArithmeticException("No se puede dividir entre 0.");
        }
        int resultado = a.aDecimal() / b.aDecimal();
        return Numero.desdeDecimal(resultado, baseResultado);
    }
}
