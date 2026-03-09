package br.com.fiapride.model;

public class veiculos {
    // Alterando de public para private
    private String individuo;
    private String placa;
    private double gasolina;


    public String getIndividuo() {
        return individuo;
    }

    public void setIndividuo(String individuo) {
        this.individuo = individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }


    public void adicionargasolina(double v) {
        if (v > 0) {
            this.gasolina += v;
        }
    }

    public void gastagasolina(double v) {
        if (this.gasolina >= v) {
            this.gasolina -= v;
        } else {
            System.out.println("Combustível insuficiente!");
        }
    }
}