package br.com.keven.livraria;
// Polimorfismo

import br.com.keven.livraria.produtos.Produto;
import java.util.ArrayList;

public class CarrinhoDeCompras {
private double total;
// private int contador = 0;

// Array
// private Produto[] produtos = new Produto[10];

// Collections - ArrayList
    private ArrayList<Produto> produtos;

    public CarrinhoDeCompras(){
        this.produtos = new ArrayList<>();
    }




    

    public void adiciona(Produto produto) {
        System.out.println("Adicionado: " + produto);
        // setProdutos(produtos);
        // this.produtos[contador] = produto;
        // contador++;
        // System.out.println("qtd: " + contador);
        this.total += produto.getValor();
        this.produtos.add(produto);
    }

    public void remove(int posicao) {
        this.produtos.remove(posicao);
    }


    public double getTotal() {
        return total;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }


    // public Produto[] getProdutos() {
    //     return produtos;
    // }

    // public void setProdutos(Produto[] produtos) {
    //     this.produtos = produtos;
    // }

    

    

}
