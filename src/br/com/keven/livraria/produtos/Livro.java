package br.com.keven.livraria.produtos;

import br.com.keven.livraria.*;


// Abstrata -> um molde, para herança e polimorfismo
public abstract class Livro implements Produto {

    // Encapsulameto
    private String nome;
    private String descricao;
    private double valor;
    private String isbn;
    private Autor autor; // Composição

    double valorDesconto = 0.3;

    // Construtor
    public Livro(Autor autor) {
        this();
        this.autor = autor;
    }

    // Sobrecarga
    public Livro() {
        this.isbn = "0000";
    }

    @Override
    public int compareTo(Produto outro) {
        
        return (int) (this.getValor() - outro.getValor());
    }

    // void -> ausencia de retorno
    @Override
    public String toString() {
        var info = """
                   ------------
                   Nome: """ + nome + "\n" +
                    "Descrição: " + descricao + "\n" +
                    "Valor: " + valor + "\n" +
                    "ISBN: " + isbn;
                    
        if (this.temAutor()) {
            // Presumindo que a classe Autor também tenha um toString() corrigido
            autor.mostrarDetalhes();
        } 
        
        return info;
}
    

    // public boolean  aplicarDescontoDe(double porcentagem) {
    //     if (porcentagem > valorDesconto) {
    //         return false;
    //     }

    //     this.valor -= this.valor * porcentagem;
    //     return true;
    // }

    boolean temAutor() {
        return this.autor != null;
    }
    
    // GETTERS E SETERS

    @Override
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public double getValorDesconto() {
        return valorDesconto;
    }

    public void setValorDesconto(double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    

    
}
