import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();
        Map<Integer, Integer> outDeg = new HashMap<>();

        // 1. Build the directed graph and track degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).push(v);
            outDeg.put(u, outDeg.getOrDefault(u, 0) + 1);
            inDeg.put(v, inDeg.getOrDefault(v, 0) + 1);
        }

        // 2. Find the starting node (outDeg - inDeg == 1, or default to pairs[0][0])
        int start = pairs[0][0];
        for (int node : outDeg.keySet()) {
            if (outDeg.get(node) - inDeg.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // 3. Iterative Hierholzer's algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = graph.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pop());
            } else {
                path.add(stack.pop());
            }
        }

        // 4. Reverse the post-order path and construct the result pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < path.size() - 1; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
