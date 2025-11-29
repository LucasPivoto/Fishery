package br.edu.unifei.ecot12.fishery;

import java.util.List;

public class LengthScore implements ScoreStrategy {

    @Override
    public float calculateScore(List<Capture> captures) {
        float totalScore = 0.0f;
        for (Capture capture : captures) {
            totalScore += capture.getLength();
        }
        return totalScore;
    }

}
