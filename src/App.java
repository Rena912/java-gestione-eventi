
import Evento.Concerto;
import Evento.Evento;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
            try(Scanner scan = new Scanner(System.in)) {
            
            System.out.println("-- Inserisci un'evento --");

            
            System.out.println("Inserisci il titolo dell'evento");
            String titolo = scan.nextLine();
            
            System.out.println("-- Inserisci la data dell'evento --");
            System.out.println("Giorno:");
            int day = scan.nextInt();
            
            System.out.println("Mese:");
            int month = scan.nextInt();
            
            System.out.println("Anno:");
            int year = scan.nextInt();
            
            System.out.println("Inserisci il Prezzo: ");
            double prezzo = scan.nextDouble();
            
            System.out.println("inserisci l'ora: ");
            int hour = scan.nextInt();

            System.out.println("Inserisci i minuti: ");
            int minute = scan.nextInt();
            
            LocalDate dataEvento = LocalDate.of(year, month, day);
            LocalTime ora = LocalTime.of(hour, minute);

            System.out.println("\n-- Inserisci i posti disponibili per l'evento --"); 
            int postiTotali = scan.nextInt(); 
            scan.nextLine();  
            
            
            Evento evento1 = new Evento(titolo, dataEvento, postiTotali);
            Concerto concerto1 = new Concerto(titolo, dataEvento, postiTotali, ora, prezzo);
            System.out.println("\n -- Evento creato -- " + evento1 + concerto1);
            
            // METODO PER PRENOTAZIONE 
            
            System.out.println("\n-- Vuoi prenotare posti per l'evento? --");
            System.out.println("\n- Digita 1 se vuoi prenotare");
            System.out.println("- Digita 2 se non vuoi prenotare\n");

            int sceltaPrenota = scan.nextInt();
            if(sceltaPrenota == 1){
                System.out.println("Quanti posti ?");
                int numeroPosti = scan.nextInt();

                if(numeroPosti == 0){
                    System.err.println("--- ERRORE!!! ---");
                } else if(numeroPosti > (evento1.getPostiTotali())){
                    System.err.println("Posti richiesti non disponibili!!");
                } else{
                    for (int i = 0;i < numeroPosti; i++) {
                        evento1.prenota();                      
                    }
                    System.out.println("\n- Hai prenotato " + evento1.getPostiPrenotati() + " posti");
                    System.out.println("- Sono disponibili " + evento1.getPostiTotali() + " posti totali");    
                }
            } else {
                System.out.println("Non hai fatto prenotazioni");
                
            }
            
            // METODO PER DISDIRE POSTI
            
            
            
            System.out.println("\n-- Vuoi disdire posti per l'evento " + evento1.getTitolo() + "? --");
            System.out.println("\n- Digita 1 se vuoi disdire");
            System.out.println("- Digita 2 se non vuoi disdire\n");
            
            int sceltaDisdici = scan.nextInt();
            
            if(sceltaDisdici == 1){
                System.out.println("Quanti posti ?");
                int postiDisdetti = scan.nextInt();
        
                if(postiDisdetti == 0){
                    System.err.println("--- ERRORE!!! ---");
                } else if(postiDisdetti > (evento1.getPostiPrenotati())){
                    System.err.println("Non puoi disdire piu posti dei prenotati!");
                } else{
                    for (int i = 0;i < postiDisdetti; i++) {
                        evento1.disdici();                      
                    }
                    System.out.println("\n-- Hai disdetto " + postiDisdetti + " posti");
                    System.out.println("-- Sono disponibili ancora " + evento1.getPostiTotali() + " posti totali");    
                }
            } else {
                System.out.println("Non hai fatto disdette");
        
            }
        }catch (InputMismatchException e) {
            System.err.println("Errore nella compilazione: " + e.getMessage());
        } finally {
            System.out.println();
            
        }
    }
        
}
    
    