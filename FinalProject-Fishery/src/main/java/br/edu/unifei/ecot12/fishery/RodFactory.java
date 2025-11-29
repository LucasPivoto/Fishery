package br.edu.unifei.ecot12.fishery;

public class RodFactory implements EquipmentsFactory {

    @Override
    public Equipment createEquipment() {
        return new Rod(0, null, null, 0, 0, null, null, 0);
    }

}
