public class Produto {
    private String descricao;
    private double valorUnitario;

    public Produto(String descricao, double valorUnitario) {
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
    }

    public String getDescricao() { return descricao; }
    public double getValorUnitario() { return valorUnitario; }

    @Override
    public String toString() {
        return "Produto: " + descricao + " | Preco: R$ " + String.format("%.2f", valorUnitario);
    }
}