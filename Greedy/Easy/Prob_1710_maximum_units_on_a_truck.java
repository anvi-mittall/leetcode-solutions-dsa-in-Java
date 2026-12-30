package Greedy.Easy;

import java.util.Arrays;

public class Prob_1710_maximum_units_on_a_truck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);
        int sum = 0;
        for (int i = 0; i < boxTypes.length; i++) {
            if (boxTypes[i][0] <= truckSize) {
                sum += boxTypes[i][0] * boxTypes[i][1];
                truckSize -= boxTypes[i][0];
            } else {
                sum += truckSize * boxTypes[i][1];
                break;
            }
        }
        return sum;
    }

    public static void main(String[] args) {

        Prob_1710_maximum_units_on_a_truck obj = new Prob_1710_maximum_units_on_a_truck();

        int[][] boxTypes = {
                { 1, 3 },
                { 2, 2 },
                { 3, 1 }
        };

        int truckSize = 4;

        int ans = obj.maximumUnits(boxTypes, truckSize);

        System.out.println("Maximum Units: " + ans);
    }
}
