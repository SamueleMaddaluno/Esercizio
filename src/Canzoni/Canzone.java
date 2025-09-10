package Canzoni;

public class Canzone {
    private String titolo;
    private int durata;


    public Canzone(String titolo, int durata){
        this.titolo=titolo;
        this.durata=durata;
    }

    public String getTitolo(){
        return titolo;
    }

    public int getDurata(){
        return durata;
    }

    @Override
    public String toString(){
        return titolo + " - "+durata+"s";
    }
    
}
