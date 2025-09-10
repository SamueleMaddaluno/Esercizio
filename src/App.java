
import Animali.Animale;
import Animali.Elefante;
import Animali.Leone;
import Animali.Serpente;
import Canzoni.Canzone;
import Playlists.Playlist;
import Prodotti.Prodotto;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        // esercizio 1
        Prodotto p1 = new Prodotto("cane");
        Prodotto p2 = new Prodotto("gatto");
        Prodotto p3 = new Prodotto("uccello");
        Prodotto p4 = new Prodotto("pesce");
        System.out.println("i prodotto totali sono: "+Prodotto.getNumeriProdotto());
        p1.infoProdotto();
        p2.infoProdotto();
        p3.infoProdotto();
        p4.infoProdotto();


        // esercizio 2
        List<Animale> animali=new ArrayList<>();

        animali.add(new Leone());
        animali.add(new Elefante());
        animali.add(new Serpente());

        for(Animale animale:animali){
            animale.emettiVerso();
        }

        Animale[]animalis=new Animale[3];

        animalis[0]=new Leone();
        animalis[1]=new Elefante();
        animalis[2]=new Serpente();
        for(int i=0; i<animalis.length;i++){
            animalis[i].emettiVerso();
        }


        // esercizio 3
        

        Playlist playlist= new Playlist();

        playlist.aggiungiCanzone(new Canzone("anima", 125));
        playlist.aggiungiCanzone(new Canzone("dorina", 200));
        playlist.aggiungiCanzone(new Canzone("rosina", 100));
        playlist.aggiungiCanzone(new Canzone("aroma", 150));

        playlist.stampaPlaylist();

        playlist.rimuoviCanzone("rosina");

       System.out.println( playlist.calcolaDurataTotale());
    }



}
