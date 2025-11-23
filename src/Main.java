import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Parte 1");
        // Teste Calculadora
        Calculadora calc = new Calculadora();
        int soma2Int = calc.somar(3, 5);
        double soma2Double = calc.somar(2.5, 4.3);
        int soma3Int = calc.somar(1, 2, 3);
        System.out.println("Somar dois inteiros (3 + 5) = " + soma2Int);
        System.out.println("Somar dois doubles (2.5 + 4.3) = " + soma2Double);
        System.out.println("Somar três inteiros (1 + 2 + 3) = " + soma3Int);

        // Teste Mensagem
        System.out.println("\n=== Mensagem ===");
        Mensagem msg = new Mensagem();
        msg.enviar("Olá, esta é uma mensagem simples.");
        msg.enviar("Repetir esta mensagem", 3);
        msg.enviar("Mensagem urgente!", true);

        System.out.println("\n=== Parte 2");
        FormaGeometrica[] formas = new FormaGeometrica[3];
        formas[0] = new Circulo("Círculo A", 2.0);
        formas[1] = new Retangulo("Retângulo B", 3.0, 4.0);
        formas[2] = new Circulo("Círculo C", 5.0);

        for (FormaGeometrica f : formas) {
            f.exibirNome();
            System.out.printf("Área: %.4f%n", f.calcularArea());
            System.out.println();
        }

        System.out.println("=== Parte 3");
        List<Animal> animais = new ArrayList<>();
        animais.add(new Cachorro());
        animais.add(new Gato());
        animais.add(new Vaca());

        for (Animal a : animais) {
            a.emitirSom();
            a.dormir();
            System.out.println();
        }

        System.out.println("=== Parte 4");
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new FuncionarioHorista("João", 1000.0, 40, 25.0)); // salarioBase, horas, valorHora
        funcionarios.add(new FuncionarioComissionado("Maria", 800.0, 5000.0, 10.0)); // vendas, percentual

        for (Funcionario f : funcionarios) {
            System.out.printf("Funcionário: %s - Salário final: R$ %.2f%n", f.getNome(), f.calcularSalario());
        }

        System.out.println("\n=== Parte 5");
        Pagamento[] pagamentos = new Pagamento[] {
            new PagamentoCartao(),
            new PagamentoPix(),
            new PagamentoBoleto()
        };

        for (Pagamento p : pagamentos) {
            p.processarPagamento();
        }
    }
}