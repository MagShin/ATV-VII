public class Mensagem {
    // apenas texto
    public void enviar(String texto) {
        System.out.println("[Mensagem] " + texto);
    }

    // texto e número de repetições
    public void enviar(String texto, int repeticoes) {
        System.out.println("[Mensagem - Repetir " + repeticoes + "x]");
        for (int i = 1; i <= repeticoes; i++) {
            System.out.println(i + ": " + texto);
        }
    }

    // texto e indicador de urgência
    public void enviar(String texto, boolean urgente) {
        if (urgente) {
            System.out.println("[Mensagem URGENTE] " + texto.toUpperCase());
        } else {
            System.out.println("[Mensagem - Não urgente] " + texto);
        }
    }
}