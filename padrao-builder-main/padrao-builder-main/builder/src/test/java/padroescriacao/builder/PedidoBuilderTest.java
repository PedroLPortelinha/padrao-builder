package padroescriacao.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o padrão Builder aplicado à montagem de Pedidos.
 *
 * Campos obrigatórios: numero, nomeCliente, ao menos um item, formaPagamento.
 * Campos opcionais: cpf, email, endereço, parcelas.
 */
class PedidoBuilderTest {

    @Test
    void deveRetornarExcecaoParaPedidoSemNumero() {
        try {
            new PedidoBuilder()
                    .setNomeCliente("Maria")
                    .addItem("Notebook")
                    .setFormaPagamento("PIX")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Número do pedido inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemNomeCliente() {
        try {
            new PedidoBuilder()
                    .setNumero(1001)
                    .addItem("Notebook")
                    .setFormaPagamento("PIX")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome do cliente inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemItens() {
        try {
            new PedidoBuilder()
                    .setNumero(1001)
                    .setNomeCliente("Maria")
                    .setFormaPagamento("PIX")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Pedido sem itens", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPedidoSemFormaPagamento() {
        try {
            new PedidoBuilder()
                    .setNumero(1001)
                    .setNomeCliente("Maria")
                    .addItem("Notebook")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Forma de pagamento inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarPedidoValidoComCamposObrigatorios() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1001)
                .setNomeCliente("Maria Oliveira")
                .addItem("Notebook Dell")
                .addItem("Mouse sem fio")
                .setFormaPagamento("PIX")
                .build();

        assertNotNull(pedido);
        assertEquals(1001, pedido.getNumero());
        assertEquals("Maria Oliveira", pedido.getNomeCliente());
        assertEquals(2, pedido.getItens().size());
        assertEquals("PIX", pedido.getFormaPagamento());
    }

    @Test
    void deveRetornarPedidoComParcelamento() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1002)
                .setNomeCliente("João Silva")
                .addItem("Smart TV 55\"")
                .setFormaPagamento("Cartão de Crédito")
                .setParcelas(12)
                .build();

        assertEquals(12, pedido.getParcelas());
    }

    @Test
    void deveRetornarPedidoComEnderecoCompleto() {
        Pedido pedido = new PedidoBuilder()
                .setNumero(1003)
                .setNomeCliente("Ana Costa")
                .addItem("Geladeira")
                .setFormaPagamento("Boleto")
                .setEnderecoLogradouro("Rua das Flores")
                .setEnderecoNumero(42)
                .setEnderecoBairro("Centro")
                .setEnderecoCidade("Juiz de Fora")
                .setEnderecoUF("MG")
                .build();

        assertEquals("Rua das Flores", pedido.getEnderecoLogradouro());
        assertEquals("MG", pedido.getEnderecoUF());
    }
}
