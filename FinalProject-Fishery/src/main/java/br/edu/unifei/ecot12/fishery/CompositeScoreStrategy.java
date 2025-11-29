package br.edu.unifei.ecot12.fishery;

import java.util.List;

public class CompositeScoreStrategy implements ScoreStrategy {

    @Override
    public float calculateScore(List<Capture> captures) {
        float scoreTotal = 0.0f;
        scoreTotal += new LengthScore().calculateScore(captures);
        scoreTotal += new WeightScore().calculateScore(captures);
        scoreTotal += new RarityScore().calculateScore(captures);
        return scoreTotal;
    }

}
