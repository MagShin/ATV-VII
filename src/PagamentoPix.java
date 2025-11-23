public class PagamentoPix extends Pagamento {
    @Override public void processarPagamento() {
        System.out.println("Pagamento realizado via Pix.");
    }
}
