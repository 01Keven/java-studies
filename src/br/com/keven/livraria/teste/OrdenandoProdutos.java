package br.com.keven.livraria.teste;
import br.com.keven.livraria.*;
import br.com.keven.livraria.produtos.Ebook;
import br.com.keven.livraria.produtos.LivroFisico;
import br.com.keven.livraria.produtos.Produto;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class OrdenandoProdutos {
    public static void main(String[] args) {
        Autor autor = new Autor();
        autor.setNome("dkasdsadjsaj");

        LivroFisico livro = new LivroFisico(autor);
        livro.setAutor(autor);
        livro.setValor(20.99);

        Ebook ebook = new Ebook(autor);
        ebook.setAutor(autor);
        ebook.setValor(19.90);


        List<Produto> produtos = Arrays.asList(livro, ebook);

        Collections.sort(produtos);

        for(Produto produto : produtos) {
            System.out.println(produto.getValor());
        }
    }
}
