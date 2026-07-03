import java.util.ArrayList;

public class CalcoloService {

  public static double calcolaMediaPonderata(ArrayList<Esame> esami){
    int CFU_Totali = 0;
    int SommaPesata = 0;
    for(Esame esame: esami){
      CFU_Totali += esame.getCfu();
      SommaPesata += esame.getVoto() * esame.getCfu();
    }
    return (double) SommaPesata/CFU_Totali;
  }

  public static double stimaVotoLaurea(double mediaPonderata){
    return mediaPonderata * 110/30; 
  }

  public static int numLodi(ArrayList<Esame> esami){
    int numLodi = 0;
    for(Esame esame: esami){
      if(esame.isLode())
        numLodi++; 
    }

    return numLodi;
  }
}
