public class FuncionarioComissionado extends Funcionario {
    private double vendas;
    private double percentualComissao;
    public FuncionarioComissionado(String nome, double salarioBase, double vendas, double percentual) {
        super(nome, salarioBase);
        this.vendas = vendas; this.percentualComissao = percentual;
    }
    @Override
    public double calcularSalario() {
        return salarioBase + vendas * (percentualComissao / 100.0);
    }
}
