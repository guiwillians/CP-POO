package br.com.fiapride.main;

import br.com.fiapride.model.veiculos;

public class SistemaPrincipal {
    public static void main(String[] args) {
        veiculos v1 = new veiculos();

        v1.setIndividuo("Carlos");
        v1.setPlaca("ABC-1234");

        v1.adicionargasolina(50);
        v1.gastagasolina(10);
        // utilizando o GET para dar mais segurança nno código
        System.out.println("Dono: " + v1.getIndividuo() + " | Placa: " + v1.getPlaca() + " | Gasolina: " + v1.getGasolina());
    }
}