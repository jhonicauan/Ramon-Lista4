package org.jhonicauan;

import java.util.Random;

public class Milho extends Biocombustivel{
    public Milho(Float quilogramas) {
        super(quilogramas);
    }

    @Override
    public Float processar(){
        return getQuilogramas() + 1000;
    }
}
