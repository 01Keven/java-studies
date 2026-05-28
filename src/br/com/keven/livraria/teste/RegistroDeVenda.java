package br.com.keven.livraria.teste;
import br.com.keven.livraria.*;
import br.com.keven.livraria.produtos.Ebook;
import br.com.keven.livraria.produtos.Produto;
import java.util.List;

public class RegistroDeVenda {
    public static void main(String[] args) {
        Autor autor = new Autor();
        autor.setNome("Keven");

        // LivroFisico livro = new LivroFisico(autor);
        // livro.setNome("Apredendo Java");
        // livro.setValor(50.90);

        Ebook ebook = new Ebook(autor);
        ebook.setValor(20.90);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        // carrinho.adiciona(livro);
        
        // if (ebook.aplicarDescontoDe(0.1)) {
        //     carrinho.adiciona(ebook);
        //     System.out.println("valor agora e: " + ebook.getValor());

        // }

        List<Produto> produtos = carrinho.getProdutos();

        // Enhanced-for
        for (Produto produto : produtos) {
            if (produto != null) {
                System.out.println(produto.getValor());
            }
            
        }
        carrinho.adiciona(ebook);
        carrinho.adiciona(ebook);
        

        // for (int i = 0; i <= produtos.length; i++) {
        //     try {
        //         Produto produto = produtos[i];
        //         if (produto != null) {
        //             System.out.println(produto.getValor());
        //         }
        //     } catch (ArrayIndexOutOfBoundsException e) {
        //         System.out.println("deu exeption no " + i);
        //     }
        // }
        
        System.out.println(carrinho.getTotal());
        

    }
}
