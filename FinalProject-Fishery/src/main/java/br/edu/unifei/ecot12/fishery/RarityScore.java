package br.edu.unifei.ecot12.fishery;

import java.util.List;

public class RarityScore implements ScoreStrategy {

    @Override
    public float calculateScore(List<Capture> capture) {
        return 50f;
    }

    //Implement a logic to calculate score based on fish rarity

}
