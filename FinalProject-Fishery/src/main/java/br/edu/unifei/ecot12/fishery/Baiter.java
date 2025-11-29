package br.edu.unifei.ecot12.fishery;

public class Baiter implements EquipmentsFactory {
    
    @Override
    public Equipment createEquipment() {
        return new Bait(0, null, null, 0, 0, null, null, null, 0);
    }

}
