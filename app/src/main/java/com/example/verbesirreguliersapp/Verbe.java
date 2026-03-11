package com.example.verbesirreguliersapp;

public class Verbe {
    public String infinitif;
    public String preterit;
    public String participe;
    public String futur;
    public String traduction;

    public Verbe(String infinitif, String preterit, String participe, String futur, String traduction) {
        this.infinitif = infinitif;
        this.preterit = preterit;
        this.participe = participe;
        this.futur = futur;
        this.traduction = traduction;
    }

    @Override
    public String toString() {
        return infinitif;
    }
}

