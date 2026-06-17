package de.minibank.model;

public class Transaktion {

    private  String typ;
    private  double betrag;



    public Transaktion(String typ, double betrag){

        this.typ=typ;
        this.betrag=betrag;
    }

    public String getTyp(){
        return typ;
    }
    public double getBetrag(){
        return betrag;
    }


    @Override
    public String toString() {
        return typ + ": " + betrag+ "Euro";
    }
}
