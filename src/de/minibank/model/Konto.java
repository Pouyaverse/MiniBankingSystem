package de.minibank.model;

import de.minibank.exception.NichtGenugGeldExepction;

import java.util.ArrayList;

public class Konto {

    private String kontonummer;
    private double kontostand;
    private Kunde kunde;

    private ArrayList<Transaktion> transktions= new ArrayList<>();

    public Konto (String kontonummer,Kunde kunde){
        this.kontonummer=kontonummer;
        this.kunde=kunde;
        this.kontostand=0;
    }


    public void einzahlen(double betrag){
        if (betrag<=0){
            throw new IllegalArgumentException("Der Betrag muss größer als 0 sein");
        }
        kontostand += betrag;
         transktions.add(new Transaktion("Einzahlen", betrag));
    }



    public void abheben(double betrag){
        if (betrag<=0){
            throw new IllegalArgumentException("Der Betrag muss größer als 0 sein");
        }
        if (betrag>kontostand){
            throw new NichtGenugGeldExepction("Nicht genug Geld auf dem Konto.");
        }
        kontostand-=betrag;
        transktions.add(new Transaktion("Abhebung", betrag));
    }



    public double getKontonummer(){
        return kontostand;
    }



    public Kunde getKunde() {
        return kunde;
    }


    public ArrayList<Transaktion> getTransktions(){return transktions;}


    @Override
    public String toString() {
        return "Konto{" + "Kontonummer=" + kontonummer
                +"Kontostand=" + kontostand
                + "Kunde=" + kunde+ "}";
    }
}