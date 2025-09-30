package Evento;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;

public class Concerto extends Evento {

    private LocalTime ora;
    private double prezzo;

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
    
    @Override
    public String toString(){
        String prezzoFormattato = String.format(" € %.2f", prezzo);
        return "\nPrezzo Biglietto: -> " + prezzoFormattato + "\nInizio -> " + ora ;

    }
}
