package calculadora;

public class Calculadora implements ICalculadora {

    private double valorA;
    private double valorB;

    /**
     * Construtor sem argumento.
     */
    public Calculadora() {
        this(0.0, 0.0);
    }

    /**
     * Construtor com argumento.
     *
     * @param valorA Um valor real.
     * @param valorB Um valor real.
     */
    public Calculadora(double valorA, double valorB) {
        setValorA(valorA);
        setValorB(valorB);
    }

    @Override
    public double getValorA() {
        return valorA;
    }

    @Override
    public double getValorB() {
        return valorB;
    }

    @Override
    public void setValorA(double valorA) {
        this.valorA = valorA;
    }

    @Override
    public void setValorB(double valorB) {
        this.valorB = valorB;
    }

    /**
     * Realiza a adição.
     *
     * @return Um valor real.
     */
    @Override
    public double getSoma() {
        return (getValorA() + getValorB());
    }

    /**
     * Realiza a subtração
     *
     * @return Um valor real.
     */
    @Override
    public double getDiferenca() {
        return (getValorA() - getValorB());
    }

    /**
     * Realiza a multiplicação.
     *
     * @return Um valor real.
     */
    @Override
    public double getProduto() {
        return (getValorA() * getValorB());
    }

    /**
     * Realiza a divisão.
     *
     * @return Um valor real.
     */
    @Override
    public double getQuociente() {
        return (getValorA() / getValorB());
    }
}
