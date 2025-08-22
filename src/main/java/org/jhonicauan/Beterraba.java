package org.jhonicauan;

import java.util.Random;

public class Beterraba extends Biocombustivel{
    public Beterraba(Float quilogramas) {
        super(quilogramas);
    }

    @Override
    public Float processar(){
        return (getQuilogramas() * 1.2f) + 1000;
    }
}
