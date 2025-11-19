public class Boleto extends Pagamento{
    private String LinhaDigitavel;

    public Boleto(String LinhaDigitavel, String nomeCliente, double valor){
        this.LinhaDigitavel = LinhaDigitavel;
        super(nomeCliente, valor);
    }

    public double processarPagamento(){
        return getValor() + (getValor() * 0.015);
    }
}