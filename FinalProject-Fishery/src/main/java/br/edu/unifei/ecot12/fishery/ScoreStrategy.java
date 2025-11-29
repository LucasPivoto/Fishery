package br.edu.unifei.ecot12.fishery;

import java.util.List;

public interface ScoreStrategy {
    public float calculateScore(List<Capture> capture);
}
