package war;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardQueue{
    private List<PlayingCard> cq = new ArrayList<>();

    public CardQueue(){}

    public boolean enqueue(PlayingCard card){
        return cq.add(card);
    }

    public boolean enqueue(PlayingCard card1, PlayingCard card2){
        return cq.add(card1) && cq.add(card2);
    }

    public PlayingCard dequeue(){
        return cq.removeFirst();
    }

    public boolean isNotEmpty(){
        return !cq.isEmpty();
    }
    public void shuffle(){
        Collections.shuffle(cq);
    }

    public void print(){
        while (this.isNotEmpty()){
            System.out.println(this.dequeue().getCardName());
        }
    }
    public int length(){
        return cq.size();
    }
}
