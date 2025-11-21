package war;

public class Main {

    void main() {
        //setup

        CardQueue allCards = new CardQueue();
        for(int i=1; i<14; i++){
            for (int j=0;j<4;j++){
                allCards.enqueue(new PlayingCard(i));
            }
        }
        allCards.shuffle();

        //giving out cards
        CardQueue p1hand = new CardQueue();
        CardQueue p2hand = new CardQueue();


        for (int i=0;allCards.isNotEmpty();i++){
            if (i %2 ==0){
                p1hand.enqueue(allCards.dequeue());
            }else {
                p2hand.enqueue(allCards.dequeue());
            }
        }

        //game
        while(p1hand.isNotEmpty() && p2hand.isNotEmpty()){
            PlayingCard cardp1 = p1hand.dequeue();
            System.out.println("Player 1 drew a "+ cardp1.getCardName());
            PlayingCard cardp2 = p2hand.dequeue();
            System.out.println("Player 2 drew a "+ cardp2.getCardName());

            if (cardp1.getCardVal() > cardp2.getCardVal()){
                //p1>p2 so p1 wins cards
                p1hand.enqueue(cardp1,cardp2);
                System.out.println("Player 1 gets both cards");
                System.out.println("Player 1 has"+ p1hand.length()+"cards. Player 2 has "+ p2hand.length()+"cards.");

            } else if (cardp1.getCardVal() < cardp2.getCardVal()){
                //p1<p2 so p2 wins cards
                p2hand.enqueue(cardp1,cardp2);
                System.out.println("Player 2 gets both cards");
                System.out.println("Player 1 has"+ p1hand.length()+"cards. Player 2 has "+ p2hand.length()+"cards.");
            } else {
                //War
                System.out.println("War declared");
                CardQueue warPile = new CardQueue();
                boolean higher = false;
                //until the values are not the same
                while (!higher) {
                    warPile.enqueue(cardp1,cardp2);

                    //Cards face down
                    warPile.enqueue(p1hand.dequeue(),p2hand.dequeue());

                    //Cards face up
                    cardp1 = p1hand.dequeue();
                    System.out.println("Player 1 drew a "+ cardp1.getCardName());
                    cardp2 = p2hand.dequeue();
                    System.out.println("Player 2 drew a "+ cardp2.getCardName());

                    //check who gets cards
                    //if equal val then continue adding to war pile
                    if (cardp1.getCardVal() > cardp2.getCardVal()){
                        p1hand.enqueue(cardp1,cardp2);
                        while (warPile.isNotEmpty()){
                            p1hand.enqueue(warPile.dequeue());
                        }
                        System.out.println("Player 1 gets all cards in war pile");
                        higher=true;
                    } else if (cardp1.getCardVal() < cardp2.getCardVal()){
                        p2hand.enqueue(cardp1,cardp2);
                        while (warPile.isNotEmpty()){
                            p2hand.enqueue(warPile.dequeue());
                        }
                        System.out.println("Player 2 gets all cards in war pile");
                        higher=true;
                    }
                }
            }

        }

        if (p1hand.isNotEmpty()){
            System.out.println("Player 1 wins");
        } else{
            System.out.println("Player 2 wins");
        }

    }
}