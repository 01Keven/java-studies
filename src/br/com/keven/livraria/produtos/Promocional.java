package br.com.keven.livraria.produtos;

@FunctionalInterface
public interface Promocional {
    public boolean aplicarDescontoDe(double porcentagem);

    // default method, não obriga a ter o metodo
    // default boolean aplicarDescontoDe(){
    //     return aplicarDescontoDe(0.1);
    // }
}
