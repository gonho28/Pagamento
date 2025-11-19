public class PrincipalPagamento {
    public static void main(String[] args) {
        CadastroPagamentos c = new CadastroPagamentos(5);

        c.adicionarpagamento(new Pix("kamyla", 100.00, "100.883.922-00"));
        c.adicionarpagamento(new Boleto("11112222", "bolsonaro", 99.00));
        c.adicionarpagamento(new CartaoCredito("Carlos", 250.00, 2));
        c.adicionarpagamento(new Pix("Barros", 800.00, "998.922.002-22"));


        c.imprimirClientes();
        c.calcularTotal();
    }
}
