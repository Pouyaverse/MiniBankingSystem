package de.minibank.service;

import de.minibank.model.Konto;
import de.minibank.model.Kunde;
import de.minibank.model.Transaktion;
import de.minibank.schnittstelle.BankService;

import java.util.ArrayList;
import java.util.List;

public class BankServiceImpl implements BankService {

  private Konto konto;

  private List<Konto> konten= new ArrayList<>();


  @Override
    public void  kontoAnlage(){
    var kunde= new Kunde("Pouya","Bakhshi");
     konto= new Konto("DE127353",kunde);
     konten.add(konto);
    System.out.println("konto würde angelegt");
    }

    @Override
    public void geldEinzahlen(){
    konto.einzahlen(500);
      System.out.println("500.0 EUro wurden eingezahlen");
    }

    @Override
    public void geldAbheben(){
    konto.abheben(200);
      System.out.println(" 200 Euro wurde abgehoben");
    }


    @Override
    public void  kontostandAnzeigen(){
      System.out.println(konto);
    }


    public void transaktionAnzeigen(){
    for (Transaktion transaktion : konto.getTransktions()){
      System.out.println(transaktion);
    }

    }
    public void kontenAnzeigen(){
    for (Konto konto : konten){
      System.out.println(konto);
    }
    }

}
