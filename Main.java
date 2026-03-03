import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Zé", "123.456.789-00");

        Produto p1 = new Produto("Notebook", 3500.00);
        Produto p2 = new Produto("Mouse sem fio", 250.00);
        Produto p3 = new Produto("Teclado Mecânico", 300.00);

        Produto p4 = new Produto("Notebook", 3500.00);

        
        Set<Produto> listaDeProdutos = new HashSet<>();
        listaDeProdutos.add(p1);
        listaDeProdutos.add(p2);
        listaDeProdutos.add(p3); 
        listaDeProdutos.add(p4); //duplicata

        Venda venda = new Venda(listaDeProdutos, cliente);

        venda.imprimirCupom();
    }
}