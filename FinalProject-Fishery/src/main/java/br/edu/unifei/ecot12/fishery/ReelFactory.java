package br.edu.unifei.ecot12.fishery;

public class ReelFactory implements EquipmentsFactory {

    @Override
    public Equipment createEquipment() {
        return new Reel(0, null, null, 0, 0, null, null, 0);
    }

}
