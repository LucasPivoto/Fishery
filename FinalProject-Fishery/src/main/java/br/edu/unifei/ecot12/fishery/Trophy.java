package br.edu.unifei.ecot12.fishery;

public class Trophy extends Reward {

    private String material;
    private String size;

    public Trophy(int idReward, String name, String description, float value, String material, String size) {
        super(idReward, name, description, value);
        this.material = material;
        this.size = size;
    }

    @Override
    public void claimReward(Fisherman fisherman) {
        if (this.isHadWon()) {
            super.claimReward(fisherman);
        } else {
            System.out.println("Trophy unavaible to " + fisherman.getName() + ". Need a victory in the tounament.");
        }
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

}
