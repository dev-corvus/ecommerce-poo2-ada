import interfaces.Identificavel;
import interfaces.Gerenciavel;
import interfaces.Notificavel;
import model.Cliente;
import model.ItemVenda;
import model.Produto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venda implements Identificavel, Gerenciavel, Notificavel {
    private String id;
    private Cliente cliente;
    private List<model.ItemVenda> itens = new ArrayList<>();
    private LocalDateTime dataCriacao;
    private String statusVenda;       // ABERTO, AGUARDANDO_PAGAMENTO, FINALIZADO
    private String statusPagamento;   // PENDENTE, PAGO

    public Venda(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.dataCriacao = LocalDateTime.now();
        this.statusVenda = "ABERTO";
        this.statusPagamento = "PENDENTE";
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public void adicionarItem(Produto produto, int quantidade, double precoVenda) {
        if (!statusVenda.equals("ABERTO")) {
            System.out.println("Não é possível adicionar itens. Venda não está aberta.");
            return;
        }
        itens.add(new ItemVenda(produto, quantidade, precoVenda));
    }

    @Override
    public void removerItem(String produtoId) {
        if (!statusVenda.equals("ABERTO")) return;
        itens.removeIf(item -> item.getProduto().getId().equals(produtoId));
    }

    @Override
    public void alterarQuantidade(String produtoId, int novaQuantidade) {
        if (!statusVenda.equals("ABERTO")) return;
        for (ItemVenda item : itens) {
            if (item.getProduto().getId().equals(produtoId)) {
                item.setQuantidade(novaQuantidade);
            }
        }
    }

    public void finalizarPedido() {
        if (itens.isEmpty() || getValorTotal() <= 0) {
            System.out.println("Não é possível finalizar: pedido vazio ou valor inválido.");
            return;
        }
        statusVenda = "AGUARDANDO_PAGAMENTO";
        notificarCliente("Pedido finalizado! Status: Aguardando pagamento.");
    }

    public void realizarPagamento() {
        if (statusVenda.equals("AGUARDANDO_PAGAMENTO")) {
            statusPagamento = "PAGO";
            notificarCliente("Pagamento realizado com sucesso!");
        }
    }

    public void entregarPedido() {
        if (statusPagamento.equals("PAGO")) {
            statusVenda = "FINALIZADO";
            notificarCliente("Seu pedido foi entregue!");
        }
    }

    public double getValorTotal() {
        return itens.stream().mapToDouble(ItemVenda::getSubtotal).sum();
    }

    @Override
    public void notificarCliente(String mensagem) {
        System.out.println("Notificando " + cliente.getNome() + ": " + mensagem);
    }
}
