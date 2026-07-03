public class Esame{
  private final int cfu;
  private final String nome; 
  private final int voto;
  private final boolean lode;

  public Esame(int cfu, String nome, int voto, boolean lode) {
    this.cfu = cfu;
    this.nome = nome;
    this.voto = voto;
    this.lode = lode;
  }
  
  public int getVoto() {
    return voto;
  }

  public boolean isLode() {
    return lode;
  }

  public int getCfu() {
    return cfu;
  }

  @Override
  public String toString(){
    return "Esame = " + nome + 
    ", CFU = " + cfu + 
    ", Voto = " + voto + ", Lode = " + lode;
  }


  
}