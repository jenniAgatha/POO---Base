public class Aparelho {
    private String nome;
    private String tipo;
    private int pesoMaximo;

    public Aparelho(String nome, String tipo, int pesoMaximo) {

        this.nome = nome;
        this.tipo = tipo;
        this.pesoMaximo= pesoMaximo;

    }

    public Aparelho(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String mudar){
        nome = mudar;

    }

    @Override
    public String toString() {
        return "Aparelho{" +
                "nome='" + nome + '\'' +
                ", tipo='" + tipo + '\'' +
                ", pesoMaximo=" + pesoMaximo +
                '}';
    }
}