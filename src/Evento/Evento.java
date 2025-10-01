package Evento;

/*  
Creare una classe Evento che abbia le seguenti proprietà:
-titolo
-data
-numero di posti in totale
-numero di posti prenotati
*/

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;

public class Evento {

/* Quando si istanzia un nuovo evento questi attributi devono essere tutti valorizzati nel costruttore, 
    tranne posti prenotati che va inizializzato a 0.*/
    
    private String titolo;

    private LocalDate data;
    
    private int postiTotali;
    
    private int postiPrenotati;

    public String postiDisdetti;
    
    public Evento
    (String titolo, LocalDate data, int postiTotali) {
        this.titolo = titolo;
        this.data = data;
        this.postiTotali = postiTotali;
        this.postiPrenotati = 0;

        
/**Inserire il controllo che la data non sia già passata e che il numero di posti totali sia positivo. 
In caso contrario sollevare eccezione. */
         
         if(data == null || data.isBefore(LocalDate.now())){
             throw new InputMismatchException("Data non Valida!");
            } else {
                this.data = data;
            }
            
        if(postiTotali <= 0){
                throw new InputMismatchException("Inserire almeno 1 posto");
            } else {
                this.postiTotali = postiTotali;
            }
            
        // metodo dii controllo sul titolo 
        
        if (titolo == null || titolo.isBlank()){
                throw new InputMismatchException("Titolo non valido");
            }else {
                this.titolo = titolo;
            }
    }
// l’override del metodo toString() in modo che venga restituita una stringa contenente: data formattata - titolo
    
        @Override
        public String toString(){
            DateTimeFormatter dataFormattata = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return "\nData: -> " + data.format(dataFormattata) + "\nEvento: -> " + titolo + "\nPosti Disponibili: -> " + postiTotali ;
        }
            /*Aggiungere metodi getter e setter in modo che:
            -titolo sia in lettura e in scrittura
            -data sia in lettura e scrittura
            -numero di posti totale sia solo in lettura
            -numero di posti prenotati sia solo in lettura
            */

    public String getTitolo() {
        return titolo;
    }
        
    public LocalDate getData() {
        return data;
    }

    public int getPostiTotali() {
        return postiTotali;
    }

    public int getPostiPrenotati() {
        return postiPrenotati;
    }

    public void setTitolo() {
        this.titolo = titolo;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    /*Vanno inoltre implementati dei metodi public che svolgono le seguenti funzioni:
        - prenota: aggiunge uno ai posti prenotati. 
    Se l’evento è già passato o non ha posti disponibili deve sollevare eccezione. */

    public void prenota(){
        if (data.isBefore(LocalDate.now())){
            throw new InputMismatchException ("Evento già passato /n impossibile prenotare");
        } else if (postiTotali < postiPrenotati){
            System.err.println("Posti Esauriti");
        } else {
            postiPrenotati++;
            postiTotali--;
        }
    }

    // disdici: riduce di uno i posti prenotati. Se l’evento è già passato o non ci sono prenotazioni solleva eccezione.

    public void disdici(){
        if(data.isBefore(LocalDate.now())){
            throw new InputMismatchException ("Non puoi disdire evento passato");
        }else if (postiPrenotati == 0 ){
            System.err.println("Non ci prenotazioni per l'evento selezionato");
        }else {
            postiPrenotati--;
            postiTotali++;
        }
    }

}
  
    