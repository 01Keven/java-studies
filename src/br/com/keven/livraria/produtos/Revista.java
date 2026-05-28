package br.com.keven.livraria.produtos;
import br.com.keven.livraria.Editora;

public class Revista implements Produto {
    private String nome;
    private String descricao;
    private double valor;
    private Editora editora;
    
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

    @Override
    public int compareTo(Produto outro) {
        return (int) (this.getValor() - outro.getValor());
    }

    @Override
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }
    public Editora getEditora() {
        return editora;
    }
    public void setEditora(Editora editora) {
        this.editora = editora;
    }

    
    
    
}
