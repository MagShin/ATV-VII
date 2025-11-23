public abstract class FormaGeometrica {
    protected String nome;

    public FormaGeometrica(String nome) {
        this.nome = nome;
    }

    public void exibirNome() {
        System.out.println("Forma: " + nome);
    }

    public abstract double calcularArea();
}