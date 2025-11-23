public class FuncionarioHorista extends Funcionario {
    private int horasTrabalhadas;
    private double valorHora;
    public FuncionarioHorista(String nome, double salarioBase, int horas, double valorHora) {
        super(nome, salarioBase);
        this.horasTrabalhadas = horas; this.valorHora = valorHora;
    }
    @Override
    public double calcularSalario() { return salarioBase + horasTrabalhadas * valorHora; }
}
