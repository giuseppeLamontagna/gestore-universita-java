import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);

    System.out.println("Gestione Esami Universita");
    System.out.println("Inserisci il tuo nome: ");
    String nomeStudente = in.nextLine();
    System.out.println("Inserisci la matricola: ");
    String matricola = in.nextLine();
    
    Studente studente = new Studente(nomeStudente, matricola);

    int scelta;

    do { 
      System.out.println("\n--- MENU ---");
      System.out.println("1. Aggiungi esame");
      System.out.println("2. Mostra esami");
      System.out.println("3. Calcola media ponderata");
      System.out.println("4. Stima voto di laurea");
      System.out.println("5. Numero di Lodi");
      System.out.println("0. Esci");
      System.out.print("Scegli un'opzione: ");   
      
      scelta = in.nextInt();
      in.nextLine();

      switch(scelta) {
        case 1:
          aggiungiEsame(in, studente);
          break;
        case 2:
          studente.mostraEsami();
          break;
        case 3:
          double media = CalcoloService.calcolaMediaPonderata(studente.getEsami());
          System.out.printf("Media ponderata: %.2f\n", media);
          break;
        case 4:
          double media1 = CalcoloService.calcolaMediaPonderata(studente.getEsami());                
          double votoLaurea = CalcoloService.stimaVotoLaurea(media1);
          System.out.printf("Stima voto di laurea: %.2f/110\n", votoLaurea);
          break;
        case 5: 
          int numLodi = CalcoloService.numLodi(studente.getEsami());
          System.out.println("Numero di Lodi: " + numLodi);
          break;
        case 0:
          System.out.println("Chiusura programma. A presto, " + studente.getNome() + "!");
          break;
        default:
          System.out.println("Scelta non valida.");

        }

    } while (scelta != 0);

    in.close();
  }

  private static void aggiungiEsame(Scanner input, Studente studente){
    System.out.print("Nome esame: ");
    String nome = input.nextLine();

    System.out.print("Voto: ");
    int voto = input.nextInt();

    System.out.print("CFU: ");
    int cfu = input.nextInt();
    input.nextLine();

    System.out.println("Lode: ");
    boolean lode = input.nextBoolean();
    
    Esame esame = new Esame(cfu, nome, voto, lode);
    studente.aggiungiEsame(esame);

    System.out.println("Esame aggiunto correttamente.");
  }
}
