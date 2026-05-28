package br.com.keven.livraria.teste;

import br.com.keven.livraria.GerenciadorDeCupons;

public class ConsultaDeDesconto {
    public static void main(String[] args) {
        GerenciadorDeCupons gerenciador = new GerenciadorDeCupons();
        Double desconto = gerenciador.validaCupom("cab01");
        // if (gerenciador.validaCupom("CU01")) {
        //     System.out.println("cupom aceito");
        // } else {
        //     System.out.println("não aceito");
        // }

        if (desconto != null) {
            System.out.println("valido: " + desconto);
        } else {
            System.out.println("nao passou");
        }
    }

}
