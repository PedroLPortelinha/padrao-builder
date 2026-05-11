package padroescriacao.builder;

/**
 * Builder responsável pela construção passo a passo de um Pedido.
 * Oferece encadeamento de métodos (method chaining) e valida os campos
 * obrigatórios no momento do build(), lançando IllegalArgumentException
 * se algum deles estiver ausente.
 *
 * Campos obrigatórios: numero, nomeCliente, ao menos um item, formaPagamento.
 */
public class PedidoBuilder {

    private Pedido pedido;

    public PedidoBuilder() {
        pedido = new Pedido();
    }

    /**
     * Constrói e retorna o Pedido após validar os campos obrigatórios.
     */
    public Pedido build() {
        if (pedido.getNumero() == 0) {
            throw new IllegalArgumentException("Número do pedido inválido");
        }
        if (pedido.getNomeCliente().equals("")) {
            throw new IllegalArgumentException("Nome do cliente inválido");
        }
        if (pedido.getItens().isEmpty()) {
            throw new IllegalArgumentException("Pedido sem itens");
        }
        if (pedido.getFormaPagamento() == null) {
            throw new IllegalArgumentException("Forma de pagamento inválida");
        }
        return pedido;
    }

    public PedidoBuilder setNumero(int numero) {
        pedido.setNumero(numero);
        return this;
    }

    public PedidoBuilder setNomeCliente(String nome) {
        pedido.setNomeCliente(nome);
        return this;
    }

    public PedidoBuilder setCpfCliente(String cpf) {
        pedido.setCpfCliente(cpf);
        return this;
    }

    public PedidoBuilder setEmailCliente(String email) {
        pedido.setEmailCliente(email);
        return this;
    }

    public PedidoBuilder setEnderecoLogradouro(String v) {
        pedido.setEnderecoLogradouro(v);
        return this;
    }

    public PedidoBuilder setEnderecoNumero(int v) {
        pedido.setEnderecoNumero(v);
        return this;
    }

    public PedidoBuilder setEnderecoBairro(String v) {
        pedido.setEnderecoBairro(v);
        return this;
    }

    public PedidoBuilder setEnderecoCidade(String v) {
        pedido.setEnderecoCidade(v);
        return this;
    }

    public PedidoBuilder setEnderecoUF(String v) {
        pedido.setEnderecoUF(v);
        return this;
    }

    public PedidoBuilder addItem(String item) {
        pedido.addItem(item);
        return this;
    }

    public PedidoBuilder setFormaPagamento(String v) {
        pedido.setFormaPagamento(v);
        return this;
    }

    public PedidoBuilder setParcelas(int v) {
        pedido.setParcelas(v);
        return this;
    }
}
