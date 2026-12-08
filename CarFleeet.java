import java.util.Arrays;

public class CarFleeet {
        public int carFleet(int target, int[] position, int[] speed) {
        if (position == null || speed == null || position.length != speed.length) {
            throw new IllegalArgumentException("Position and speed arrays must have the same length");
        }

        int n = position.length;
        double[][] cars = new double[n][2];
        
        for (int i = 0; i < n; i++) {
            if (speed[i] <= 0) {
                throw new IllegalArgumentException("Car speeds must be positive");
            }
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }        
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));
        int fleets = 0;
        double maxTime = 0.0;
        for (int i = 0; i < n; i++) {
            if (cars[i][1] > maxTime) {
                fleets++;
                maxTime = cars[i][1]; 
            }
        }
        return fleets;
    }
}
