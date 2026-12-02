class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        boolean[] visited = new boolean[rooms.size()];
        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.offer(0);
        int count = 0;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            count++; // Count how many distinct rooms we entered

            for (int key : rooms.get(curr)) {
                if (!visited[key]) {
                    visited[key] = true;
                    queue.offer(key);
                }
            }
        }

        return count == rooms.size();
    }
}
