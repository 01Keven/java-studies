package br.com.keven.livraria.teste;
import br.com.keven.livraria.*;
import br.com.keven.livraria.produtos.Ebook;
import br.com.keven.livraria.produtos.LivroFisico;

public class RegrasDeDesconto {

    public static void main(String[] args) {

        Autor autor = new Autor();

        autor.setNome("Kewven");

        LivroFisico livro = new LivroFisico(autor);

        livro.setValor(60.90);

        Autor autor2 = new Autor();

        autor2.setNome("Kewven");


        LivroFisico livro2 = new LivroFisico(autor);

        livro2.setValor(60.90);

        Ebook ebook = new Ebook(autor);
        ebook.setNome("Linux");
        ebook.setValor(40.90);

        if (!livro.aplicarDescontoDe(0.3)) {
            System.out.println("----------------------");
            System.out.println("Nao pode ser mais que 30% de desconto");
        } else {
            System.out.println("Valor do livro com desconto: " + livro.getValor());
        }

        if (!ebook.aplicarDescontoDe(0.12)) {
            System.out.println("----------------------");
            System.out.println("Nao pode ser mais que 15% de desconto");
        } else {
            System.out.println("Valor do ebook com desconto: " + ebook.getValor());
        }
    }
}
