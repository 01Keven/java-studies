package br.com.keven.livraria.teste;
import br.com.keven.livraria.*;
import br.com.keven.livraria.produtos.Ebook;
import br.com.keven.livraria.produtos.Livro;
import br.com.keven.livraria.produtos.LivroFisico;

public class CadastroLivros {
public static void main(String[] args) {
        
        Autor autor = new Autor();
        autor.setNome("Keven");
        autor.setEmail("keven@gmail.com");
        
        Livro livro = new LivroFisico(autor);
        livro.setNome("Java");
        livro.setDescricao("Java Tutorial");
        livro.setValor(60.90);
        livro.setIsbn("1234");
        
        Autor autor2 = new Autor();
        autor2.setNome("Keven");
        autor2.setEmail("keven@gmail.com");
        
        Livro livro2 = new LivroFisico(autor);
        livro2.setNome("Java2");
        livro2.setDescricao("Java Tutorial2");
        livro2.setValor(60.90);
        // livro2.setIsbn("12345");

        livro.setAutor(autor);
        livro2.setAutor(autor2);

        Ebook ebook = new Ebook(autor);
        ebook.setNome("Linux");


        System.out.println(ebook);
        System.out.println(livro);
    }
}
