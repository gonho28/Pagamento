public class CadastroPagamentos{
    private Pagamento[] pagamentos;
    private int quantidade;

    public CadastroPagamentos(int quantidade){
        this.pagamentos = new Pagamento[quantidade];
        this.quantidade = 0;
        }

    public void adicionarpagamento(Pagamento pagamentos){
        if(quantidade < this.pagamentos.length){
            this.pagamentos[quantidade] = pagamentos;
            quantidade++;
        }
        else{
            System.out.println("Não há espaço para novos pagamentos.");
        }
    }

    public void calcularTotal(){
        double total = 0;
        for(int i = 0; i <  quantidade; i++){
            total += pagamentos[i].processarPagamento();
        }
    }

    public void imprimirClientes(){
        for(int i = 0; i < quantidade; i++){
            System.out.println("O Cliente: " + pagamentos[i].getNomeCliente() + 
            "\n Com valor de compra: " + pagamentos[i].processarPagamento()); 
        }
    }
}