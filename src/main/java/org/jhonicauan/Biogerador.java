package org.jhonicauan;

public class Biogerador {
    private Float potenciaAtual;
    private  Float cargaAtual;
    private Float cargaMaxima;

    public Biogerador(){
        this.cargaAtual = 0f;
        this.potenciaAtual = 0f;
        this.cargaMaxima = 0f;
    }

    public Float getPotenciaAtual() {
        return potenciaAtual;
    }

    public void setPotenciaAtual(Float potenciaAtual) {
        this.potenciaAtual = potenciaAtual;
    }

    public Float getCargaAtual() {
        return cargaAtual;
    }

    public void setCargaAtual(Float cargaAtual) {
        this.cargaAtual = cargaAtual;
    }

    public Float getCargaMaxima() {
        return cargaMaxima;
    }

    public void setCargaMaxima(Float cargaMaxima) {
        this.cargaMaxima = cargaMaxima;
    }

    public void carregar(Biocombustivel b){
        if(this.cargaAtual == 5) throw new GeradorCheioException("O gerador esta cheio");
        this.potenciaAtual += b.getQuilogramas() * 2.36f;
        this.cargaAtual++;
    }
}
