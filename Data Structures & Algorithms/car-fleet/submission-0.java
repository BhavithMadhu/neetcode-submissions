
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        ArrayList<double[]> cars = new ArrayList<>();

        for (int i = 0; i < position.length; i++) {

            double arrivalTime = (double)(target - position[i]) / speed[i];

            cars.add(new double[]{position[i], arrivalTime});
        }

        cars.sort((a, b) -> Double.compare(b[0], a[0]));

        int fleets = 0;
        double previousFleetTime = 0;

        for (int i = 0; i < cars.size(); i++) {

            double currentTime = cars.get(i)[1];

            if (currentTime > previousFleetTime) {
                fleets++;
                previousFleetTime = currentTime;
            }
        }

        return fleets;
    }
}
