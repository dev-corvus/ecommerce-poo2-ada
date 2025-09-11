import model.Cliente;
import model.Produto;

public class Main {
    public static void main(String[] args) {
        // Criando clientes
        Cliente cliente1 = new Cliente("1", "João", "12345678900", "01/02/2003");

        // Criando produtos
        Produto produto1 = new Produto("1", "Notebook", 3500.0);
        Produto produto2 = new Produto("2", "Mouse", 150.0);

        // Criando venda
        Venda venda = new Venda("1", cliente1, "01/02/2003");

        // Adicionando itens
        venda.adicionarItem(produto1, 1, 3400.0);
        venda.adicionarItem(produto2, 2, 140.0);

        // Alterando quantidade
        venda.alterarQuantidade("2", 3);

        // Finalizando pedido
        venda.finalizarPedido();

        // Realizando pagamento
        venda.realizarPagamento();

        // Entregando pedido
        venda.entregarPedido();

        System.out.println("Valor total da venda: R$" + venda.getValorTotal());
    }
}
