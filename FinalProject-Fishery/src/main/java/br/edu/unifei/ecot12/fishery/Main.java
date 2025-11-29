package br.edu.unifei.ecot12.fishery;

import java.util.Date;

public class Main {

    public static void main(String[] args) {

        System.out.println("\n\n---  WELCOME TO THE INTEGRATED FISHERING SYSTEM  ---");


        // First Part: Setup Entities

        Date dataNasc = new Date();
        Date dateIssue = new Date();
        Date dateValidity = new Date();
        Date beginingPeriod = new Date();
        Date deadlinePeriod = new Date();
        Date cap = new Date();

        Fisherman j = new Fisherman(1, "Jack", "jack.sparrow@carrierpidgeon.com", dataNasc);

        j.setLicense(new License(0, "Himself", dateIssue, dateValidity, "Pirate", j, true));

        Local caribbean = new Local(201, "Caribbean Sea", "-22.1,-45.5", 5.0f);
        Weather weather = new Weather(301, "Clean", 25.0f, 10.0f, "Clean", 0.05f, caribbean);
        WaterCondition wc = new WaterCondition(302, 22.5f, 7.2f, 8.5f, caribbean);
        caribbean.setWeather(weather);
        caribbean.setWaterCondition(wc);

        Period hunt = new Period(303, beginingPeriod, deadlinePeriod);
        hunt.issueAlert(weather);

        Ship ship = new Ship(401, "Black Pearl", "Large Vessel", 500.0f);


        // Second part: Setup Method Factory Pattern for Scoring

        EquipmentsFactory rodFactory = new RodFactory();
        EquipmentsFactory reelFactory = new ReelFactory();
        EquipmentsFactory baitFactory = new Baiter();

        Equipment rod = rodFactory.createEquipment();
        Equipment reel = reelFactory.createEquipment();
        Equipment bait = baitFactory.createEquipment();

        j.getInventory().addItem(rod);
        j.getInventory().addItem(reel);
        j.getInventory().addItem(bait);


        // Third Part: Fishery Execution

        ScoreStrategy ss = new CompositeScoreStrategy();
        Fishery fy = new Fishery(501, beginingPeriod, "Peaceful Fishering", j, caribbean, ss, weather);
        fy.addShip(ship);

        Fish mb = new Fish(601, "White Whale", "Mobinus Dickus", 50.0f);
        FishingMethods flyFishing = new FishingMethods(602, "Fly Fishing", "SECRET", rod);

        Capture capture = new Capture(701, cap, 3.2f, 55.0f, false, mb, null, flyFishing, fy);

        Biometry biometry = new Biometry(801, 55.0f, 3.2f, 15.0f, "Dead", capture);
        capture.setBiometry(biometry);

        if (capture.validateCapture()) {
            fy.registerCapture(capture);
        }


        // Fourth Part: Final Results

        fy.finishFishery();

        float scoreFinal = fy.calculateTotalScore();

        System.out.println("\n---  FINAL RESULTS  ---");
        System.out.println("Place: " + caribbean.getName() + " Is acessible? " + caribbean.acessibleByBoat());
        System.out.println("Total Score: " + scoreFinal + " pontos.");

        Reward t = new Trophy(901, "Whale Oil", "Great quantity of whale oil", 100.0f, "Oil", "1000L");
        t.setHadWon(true);
        t.claimReward(j);

        System.out.println("--- System End ---");
    }
}
