import java.util.ArrayList;

public class Studente {
  private final String nome;
  private final String matricola;
  private ArrayList<Esame> esami;

  public Studente(String nome, String matricola) {
    this.nome = nome;
    this.matricola = matricola;
    this.esami = new ArrayList<>();
  }
  
  public String getNome() {
    return nome;
  }

  public ArrayList<Esame> getEsami() {
    return esami;
  }

  public void aggiungiEsame(Esame esame){
    esami.add(esame);
  }

  public void mostraEsami(){
    if(esami.isEmpty()) return;

    System.out.println("\nLista esami:");
    for(Esame esame: esami){
      System.out.println("- " + esame);
    }
    
  }

}
