class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final var graph = buildGraph(flights);
        final var prices = new int[n][k + 5];
        for (var row : prices) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        //[cost, src, stopCount]
        final var minHeap = new PriorityQueue<int[]>((a, b) -> a[0] - b[0]);
        minHeap.add(new int[]{0, src, -1});

        while (!minHeap.isEmpty()) {
            final var poll = minHeap.poll();
            final var currCost = poll[0];
            final var currSrc = poll[1];
            final var stops = poll[2];

            if (currSrc == dst) {
                return currCost;
            }

            if (stops == k || currCost > prices[currSrc][stops+1]) {
                continue;
            }

            for (var nei : graph.getOrDefault(currSrc, List.of())) {
                final var nextCost = currCost + nei[1];
                final var nextStops = stops + 1;
                if (nextCost < prices[nei[0]][nextStops+1]) {
                    prices[nei[0]][nextStops+1] = nextCost;
                    minHeap.add(new int[]{nextCost, nei[0], nextStops});
                }
            }


        }

        return -1;
    }

    private Map<Integer, List<int[]>> buildGraph(int[][] flights) {
        final var result = new HashMap<Integer, List<int[]>>();

        for (var flight : flights) {
            result.computeIfAbsent(flight[0], k -> new ArrayList<int[]>())
                .add(new int[] {flight[1], flight[2]});
        }

        return result;
    }
}
