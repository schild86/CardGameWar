package war;

public class PlayingCard {
    private final int cardval;
    private final String name;

    private String cardName (int val){
        if (1<val & val <11){ return Integer.toString(val);}
        else if (val==11) {return "Jack";}
        else if (val==12) {return "Queen";}
        else if (val==13) {return "King";}
        else {return "Ace";}
    }

    public PlayingCard(int val){
        cardval = val;
        name = cardName(cardval);
    }

    public int getCardVal(){return cardval;}
    public String getCardName(){return name;}
}
