// Create a min heap keeping track of how many
// result will be the max size recorded while processing
class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        intervals.sort((a, b) -> a.start - b.start);

        final var minHeap = new PriorityQueue<Integer>();
        var minRooms = 0;

        for (final var range : intervals) {
            if (!minHeap.isEmpty() && minHeap.peek() <= range.start) {
                minHeap.poll();
            }

            minHeap.add(range.end);

            minRooms = Math.max(minRooms, minHeap.size());
        }

        return minRooms;
    }
}
