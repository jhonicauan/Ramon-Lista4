package org.jhonicauan;

import java.util.Random;

public class Biocombustivel {
    private Float quilogramas;

    public Biocombustivel(Float quilogramas){
        this.quilogramas = quilogramas;
    }

    public Biocombustivel(){
        this.quilogramas = 1000f;
    }

    public Float getQuilogramas() {
        return quilogramas;
    }

    public void setQuilogramas(Float quilogramas) {
        this.quilogramas = quilogramas;
    }

    public Float processar(){
        Random random = new Random();
        return this.quilogramas * random.nextInt(3);
    }
}
