package br.com.keven.livraria.produtos;
import br.com.keven.livraria.*;


public class LivroFisico extends Livro implements Promocional {
    double valorDescontoLivroFisico = 0.2;

    public LivroFisico(Autor autor) {
        super(autor);
    }

    public double getTaxaImpressao(){
        return this.getValor() * 0.05;
    }
 
    @Override // Metodo reescrito
    public boolean aplicarDescontoDe(double porcentagem) {
        if (porcentagem > valorDescontoLivroFisico) {
            return false;
        }
        
        // delegando para a classe pai Livro
        setValor(getValor() - getValor() * porcentagem);
        return true;
    }
    

    



}
