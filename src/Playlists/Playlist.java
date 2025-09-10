package Playlists;

import Canzoni.Canzone;
import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private List<Canzone> brani;

    public Playlist(){
        brani=new ArrayList<>();
    }

    public void aggiungiCanzone(Canzone c){
        brani.add(c);
    }

    public void rimuoviCanzone(String titoloBrano){
        for(Canzone canzoni :brani){
            if (canzoni.getTitolo().equalsIgnoreCase(titoloBrano)){
                brani.remove(canzoni);
            }
            
        }
    }

    public void stampaPlaylist(){
        for (Canzone canzoni : brani){
             System.out.println(canzoni);
        }
    }

    public String calcolaDurataTotale(){
        int totale=0;
        for(Canzone c:brani){
            totale+=c.getDurata();
        }
        return "la playlist dura "+totale+"s";
    }



}
