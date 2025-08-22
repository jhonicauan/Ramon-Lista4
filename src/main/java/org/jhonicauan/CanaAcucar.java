package org.jhonicauan;

import java.util.Random;

public class CanaAcucar extends  Biocombustivel{

    public CanaAcucar(Float quilogramas) {
        super(quilogramas);
    }

    @Override
    public Float processar(){
        Random random = new Random();
        return getQuilogramas() * 3.5f;
    }
}
