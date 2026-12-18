package algo.heaps;

import java.util.PriorityQueue;

/*
Given a list of points in the form [[x1, y1], [x2, y2], ... [xn, yn]] and an integer k,
find the k closest points to the origin (0, 0) on the 2D plane.

The distance between two points (x, y) and (a, b) is calculated using the formula:

√(x1 - a2)2 + (y1 - b2)2
Return the k closest points in any order.

Input:
points = [[3,4],[2,2],[1,1],[0,0],[5,5]]
k = 3
Output:
[[2,2],[1,1],[0,0]]
 */
public class Heap_k_closest_points_to_origin {

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<long[]> maxHeap = new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0]));

        for (int i = 0; i < points.length; i++) {
            long x = (long) points[i][0];
            long y = (long) points[i][1];
            long distance = x*x + y*y;
            if (maxHeap.size() < k) {
                maxHeap.offer(new long[]{distance, i});
            } else {
                long maxHeapDistance = maxHeap.peek()[0];
                if (distance < maxHeapDistance) {
                    maxHeap.poll();
                    maxHeap.offer(new long[]{distance, i});
                }
            }
        }

        int[][] result = new int[k][];
        for (long[] entry : maxHeap) {
            result[--k] = points[(int) entry[1]];
        }

        return result;
    }

}
