import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] visited = new boolean[n];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        minHeap.offer(new int[]{0, 0});
        
        int totalCost = 0;
        int edgesUsed = 0;
        
        while (edgesUsed < n && !minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int cost = current[0];
            int currNode = current[1];
            
            if (visited[currNode]) {
                continue;
            }
            
            visited[currNode] = true;
            totalCost += cost;
            edgesUsed++;
    
            int x1 = points[currNode][0];
            int y1 = points[currNode][1];   
            
            for (int nextNode = 0; nextNode < n; nextNode++) {
                if (!visited[nextNode]) {
                    int dist = Math.abs(x1 - points[nextNode][0]) + Math.abs(y1 - points[nextNode][1]);
                    minHeap.offer(new int[]{dist, nextNode});
                }
            }
        }
        return totalCost;
    }
}
