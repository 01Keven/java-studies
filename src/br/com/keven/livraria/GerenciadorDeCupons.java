package br.com.keven.livraria;

import java.util.HashMap;
import java.util.Map;

public class GerenciadorDeCupons {
    // private List<String> cupons;
    // private Set<String> cupons;
    private final Map<String, Double> cupons;

    public GerenciadorDeCupons() {
        // this.cupons = new HashSet<>();
        this.cupons = new HashMap<>();    
        // rhis.cupons = Arrays.asList("CUP01","CUP02","CUP03","CUP04","CUP05");
        // cupons.addAll(Arrays.asList("CUP01","CUP02","CUP03","CUP04","CUP05"));
        cupons.put("cab01", 5.99);
    }

    public Double validaCupom(String cupom) {
        return this.cupons.get(cupom);
    }

    // public void setCupons(Set<String> cupons) {
    //     this.cupons = cupons;
    // }
}
