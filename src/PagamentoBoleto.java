public class PagamentoBoleto extends Pagamento {
    @Override public void processarPagamento() {
        System.out.println("Pagamento realizado com boleto bancário.");
    }
}
