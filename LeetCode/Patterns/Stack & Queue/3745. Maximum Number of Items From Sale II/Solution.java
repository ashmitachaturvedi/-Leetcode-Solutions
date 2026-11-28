
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Find maximum factor
        int maxFactor = 0;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
        }

        // Step 2: Frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Calculate gain using multiples
        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {

            int count = 0;

            for (int j = f; j <= maxFactor; j += f) {
                count += freq[j];
            }

            gain[f] = count - 1;
        }

        // Step 4: Sort items by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        int minPrice = items[0][1];

        long remaining = budget;
        long answer = 0;

        // Step 5: Buy economical bonus copies
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // Bonus purchase is not economical
            if (2L * minPrice < price) {
                break;
            }

            if (gain[factor] == 0) {
                continue;
            }

            // Maximum bonus copies we can afford
            long take = Math.min(
                (long) gain[factor],
                remaining / price
            );

            remaining -= take * price;

            // Each gives 2 total items
            answer += 2 * take;
        }

        // Step 6: Spend remaining budget on cheapest item
        answer += remaining / minPrice;

        return (int) answer;
    }
}
