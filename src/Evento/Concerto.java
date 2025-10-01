package Evento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;

public class Concerto extends Evento {
    /*Creare una classe Concerto che estende Evento, che ha anche gli attributi :
    - ora (LocalTime)
    - prezzo
    */
    private LocalTime ora;
    private double prezzo;

    // Aggiungere questi attributi nel costruttore e implementarne getter e setter.

    public Concerto(String titolo, LocalDate data, int postiTotali, LocalTime ora, double prezzo) {
        super(titolo, data, postiTotali);
        this.ora = ora;
        this.prezzo = prezzo;

    
    }


    public LocalTime getOra() {
        return ora;
    }

    public void setOra(LocalTime ora) {
        if(ora == null || ora.isBefore(LocalTime.now())){
            throw new InputMismatchException("Ora non valida");
        }
        this.ora = ora;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }
    /* Aggiungere i metodi per restituire data e ora formattata e prezzo formattato (##,##€) 
    Fare l’ override del metodo toString() in modo che venga restituita una stringa del tipo: data e ora formattata - titolo - prezzo formattato
     */
    @Override
    public String toString(){
        String prezzoFormattato = String.format(" € %.2f", prezzo);
        return "\nPrezzo Biglietto: -> " + prezzoFormattato + "\nInizio -> " + ora ;

    }
}
