package LeetCode;

import java.util.Scanner;

public class LightsRoad {

    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        // Convert difference array to prefix coverage
        for (int i = 1; i < n; i++) {
            diff[i] += diff[i - 1];
        }

        int added = 0;

        for (int i = 0; i < n; i++) {
            if (diff[i] == 0) {
                added++;
                i += 2;
            }
        }

        return added;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of positions: ");
        int n = sc.nextInt();

        int[] lights = new int[n];

        System.out.println("Enter the lights array elements:");

        for (int i = 0; i < n; i++) {
            lights[i] = sc.nextInt();
        }

        LightsRoad obj = new LightsRoad();

        int result = obj.minLights(lights);

        System.out.println("Minimum additional lights required: " + result);

        sc.close();
    }
}

// input n=4
// input lights = [0, 1, 0, 1]
// output = 0

// input n=4
// input lights = [0, 0, 0, 1]
// output = 2