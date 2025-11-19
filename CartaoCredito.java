public class CartaoCredito extends Pagamento {
    private int parcelas;

    public CartaoCredito(String nomeCliente, double valor, int parcelas) {
        super(nomeCliente, valor);
        this.parcelas = parcelas;
    }

    public double processarPagamento() {
        return getValor() + (getValor() * 0.02);
    }
}

