package model;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidade;

    // Construtor padrão
    public Produto() {
        this.codigo = 0;
        this.nome = "Sem nome";
        this.preco = 0.0;
        this.quantidade = 0;
    }

    // Construtor parametrizado
    public Produto(int codigo, String nome, double preco, int quantidade) {
        setCodigo(codigo);
        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        if (codigo >= 0) {
            this.codigo = codigo;
        } else {
            this.codigo = 0;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        } else {
            this.nome = "Inválido";
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            this.preco = 0;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        } else {
            this.quantidade = 0;
        }
    }

    // Método específico 1
    public double calcularTotal() {
        return preco * quantidade;
    }

    // Método específico 2
    public void adicionarQuantidade(int valor) {
        if (valor > 0) {
            quantidade += valor;
        }
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
               "\nNome: " + nome +
               "\nPreço: " + preco +
               "\nQuantidade: " + quantidade +
               "\nTotal: " + calcularTotal();
    }
}