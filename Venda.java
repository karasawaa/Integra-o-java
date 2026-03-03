import java.util.Set;

public class Venda {
    private Set<Produto> produtos;
    private Cliente cliente;

    public Venda(Set<Produto> produtos, Cliente cliente) {
        this.produtos = produtos;
        this.cliente = cliente;
    }

    public double calcularTotal() {
        double total = 0.0;
        if (produtos != null) {
            for (Produto produto : produtos) {
                if (produto != null) {
                    total += produto.getPreco();
                }
            }
        }
        return total;
    }
    
    public void imprimirCupom() {
        System.out.println("_____Resumo da Venda_____");
        System.out.println(cliente.toString());
        System.out.println("Itens comprados:");
        for (Produto p : produtos) {
            System.out.println(" - " + p.toString());
        }
        System.out.println("___________________");
        System.out.println("Total a pagar: R$ " + String.format("%.2f", calcularTotal()));
    }
}