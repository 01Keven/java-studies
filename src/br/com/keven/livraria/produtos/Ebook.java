package br.com.keven.livraria.produtos;
// Uma extensão de Livro para evitar repetição
// Herança

import br.com.keven.livraria.Autor;

public class Ebook extends Livro implements Promocional {

    private String waterMarker;
    double valorDescontoEbook = 0.15;


    public Ebook(Autor autor) {
        super(autor); // deletagar para o construtor do Livro 
    }

    @Override
    public boolean aplicarDescontoDe(double porcentagem) {
        if (porcentagem > valorDescontoEbook) {
            return false;
        }

        setValor(getValor() - getValor() * porcentagem);
        return true;
    }

    public String getWaterMarker() {
        return waterMarker;
    }

    public void setWaterMarker(String waterMarker) {
        this.waterMarker = waterMarker;
    }



    
}
