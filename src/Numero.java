public class Numero {
    private String valor;
    private int base;

    public Numero(String valor, int base) {
        this.valor = valor;
        this.base = base;
    }

    public int aDecimal() {
        return Integer.parseInt(valor, base);
    }

    public static Numero desdeDecimal(int valorDecimal, int baseDestino) {
        String valorEnBase = Integer.toString(valorDecimal, baseDestino).toUpperCase();
        return new Numero(valorEnBase, baseDestino);
    }

    public String getValor() {
        return valor;
    }

    public int getBase() {
        return base;
    }

    @Override
    public String toString() {
        return valor + " (base " + base + ")";
    }
}
