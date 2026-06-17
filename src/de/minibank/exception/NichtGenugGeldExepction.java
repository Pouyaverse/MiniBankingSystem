package de.minibank.exception;

public class NichtGenugGeldExepction extends RuntimeException{

    public  NichtGenugGeldExepction( String nachricht){
        super(nachricht);

    }
}
