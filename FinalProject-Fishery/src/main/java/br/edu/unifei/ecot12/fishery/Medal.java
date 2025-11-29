package br.edu.unifei.ecot12.fishery;

public class Medal extends Reward {

    private String type;
    private String unlockCondition;

    public Medal(int idReward, String name, String description, float value, String type, String unlockCondition) {
        super(idReward, name, description, value);
        this.type = type;
        this.unlockCondition = unlockCondition;
    }

    @Override
    public void claimReward(Fisherman fisherman) {
        if (this.isHadWon()) {
            super.claimReward(fisherman);
        } else {
            System.out.println(fisherman.getName() + " did not meet the unlock condition: " + this.unlockCondition);
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUnlockCondition() {
        return unlockCondition;
    }

    public void setUnlockCondition(String unlockCondition) {
        this.unlockCondition = unlockCondition;
    }

}
