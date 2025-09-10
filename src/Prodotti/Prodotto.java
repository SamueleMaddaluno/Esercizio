package Prodotti;

public class Prodotto {
    private String nome;
    private int codiceProdotto;
    private static int contatoreProdotti;

    public Prodotto(String nome){
        contatoreProdotti+=1;
        codiceProdotto=contatoreProdotti;
        this.nome=nome;
    }
    public static int getNumeriProdotto(){
        return contatoreProdotti;
    }
    public void infoProdotto(){
        System.out.println("il nome del prodotto è "+nome+", il suo codice identidicativo è "+ codiceProdotto);
    }

}
