package de.minibank;


import de.minibank.service.BankServiceImpl;

public class Main {
    public static void main(String[] args){
        try {

            BankServiceImpl bankService = new BankServiceImpl();


            bankService.kontoAnlage();
            bankService.geldEinzahlen();
            bankService.kontostandAnzeigen();

            bankService.geldAbheben();
            bankService.kontostandAnzeigen();

            bankService.transaktionAnzeigen();

            bankService.kontenAnzeigen();
        }
        catch (NegativeArraySizeException e){
            System.out.println("Fehler:" + e.getMessage());
        }



    }
}
