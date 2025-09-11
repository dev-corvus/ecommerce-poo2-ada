package interfaces;

import model.Produto;

public interface Gerenciavel {
    void adicionarItem(Produto produto, int quantidade, double precoVenda);
    void removerItem(String produtoId);
    void alterarQuantidade(String produtoId, int novaQuantidade);
}
