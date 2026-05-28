package br.com.keven.livraria;

public class Autor {

    String nome;
    String email;
    
    public void mostrarDetalhes(){
        System.out.println("----Dados do Autor----");
        System.out.println(nome);
        System.out.println(email);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    

}
