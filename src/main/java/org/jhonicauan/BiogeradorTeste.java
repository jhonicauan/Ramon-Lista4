package org.jhonicauan;

import java.util.ArrayList;

public class BiogeradorTeste {
    public static void main(String[] args) {
        ArrayList<Biocombustivel> combustiveis = new ArrayList<>();
        combustiveis.add(new CanaAcucar(2000f));
        combustiveis.add(new Beterraba(3000f));
        combustiveis.add(new Milho(1500f));
        combustiveis.add(new Beterraba(3500f));
        combustiveis.add(new Beterraba(2000f));
        Biogerador biogerador = new Biogerador();
        combustiveis.forEach(combustivel ->{
            biogerador.carregar(combustivel);
        });

        System.out.printf("Potencia gerada %.2f e carga atual %.2f",biogerador.getPotenciaAtual(),biogerador.getCargaAtual());
    }
}
