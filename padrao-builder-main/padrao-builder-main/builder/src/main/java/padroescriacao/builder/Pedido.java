package padroescriacao.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * Produto final do padrão Builder.
 * Representa um pedido de uma loja virtual com todos os seus atributos.
 * Os setters têm visibilidade de pacote — apenas o PedidoBuilder deve usá-los.
 */
public class Pedido {

    private int numero;
    private String nomeCliente;
    private String cpfCliente;
    private String emailCliente;
    private String enderecoLogradouro;
    private int enderecoNumero;
    private String enderecoBairro;
    private String enderecoCidade;
    private String enderecoUF;
    private List<String> itens;
    private String formaPagamento;
    private int parcelas;

    public Pedido() {
        this.numero = 0;
        this.nomeCliente = "";
        this.itens = new ArrayList<>();
        this.parcelas = 1;
    }

    public int getNumero()               { return numero; }
    public String getNomeCliente()        { return nomeCliente; }
    public String getCpfCliente()         { return cpfCliente; }
    public String getEmailCliente()       { return emailCliente; }
    public String getEnderecoLogradouro() { return enderecoLogradouro; }
    public int getEnderecoNumero()        { return enderecoNumero; }
    public String getEnderecoBairro()     { return enderecoBairro; }
    public String getEnderecoCidade()     { return enderecoCidade; }
    public String getEnderecoUF()         { return enderecoUF; }
    public List<String> getItens()        { return itens; }
    public String getFormaPagamento()     { return formaPagamento; }
    public int getParcelas()              { return parcelas; }

    void setNumero(int numero)                       { this.numero = numero; }
    void setNomeCliente(String nomeCliente)           { this.nomeCliente = nomeCliente; }
    void setCpfCliente(String cpfCliente)             { this.cpfCliente = cpfCliente; }
    void setEmailCliente(String emailCliente)         { this.emailCliente = emailCliente; }
    void setEnderecoLogradouro(String v)              { this.enderecoLogradouro = v; }
    void setEnderecoNumero(int v)                     { this.enderecoNumero = v; }
    void setEnderecoBairro(String v)                  { this.enderecoBairro = v; }
    void setEnderecoCidade(String v)                  { this.enderecoCidade = v; }
    void setEnderecoUF(String v)                      { this.enderecoUF = v; }
    void addItem(String item)                         { this.itens.add(item); }
    void setFormaPagamento(String v)                  { this.formaPagamento = v; }
    void setParcelas(int v)                           { this.parcelas = v; }
}
