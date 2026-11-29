public class PlateCalculator {
    private double[] lbsPlates = {45.0, 35.0, 25.0, 10.0, 5.0, 2.5};
    private double[] kgPlates = {25.0, 20.0, 15.0, 10.0, 5.0, 2.5, 1.25};

    public String calculatePlates(double targetWeight, double barWeight, boolean isKg) {
        double[] plates;
        String unit;

        if (isKg) {
            plates = kgPlates;
            unit = "kg";
        } else {
            plates = lbsPlates;
            unit = "lb";
        }

        double weightPerSide = (targetWeight - barWeight) / 2.0;

        if (weightPerSide == 0) {
            return "No plates needed (just the bar).";
        }

        String result = "Plates per side:\n";
        boolean addedPlate = false;

        for (int i = 0; i < plates.length; i++) {
            double currentPlate = plates[i];
            int count = (int) (weightPerSide / currentPlate);

            if (count > 0) {
                addedPlate = true;
                weightPerSide = weightPerSide - (count * currentPlate);

                if (currentPlate % 1 == 0) {
                    result = result + "- " + count + " x " + (int) currentPlate + " " + unit + "\n";
                } else {
                    result = result + "- " + count + " x " + currentPlate + " " + unit + "\n";
                }
            }
        }

        if (!addedPlate) {
            return "No plates needed (just the bar).";
        }

        return result;
    }
}