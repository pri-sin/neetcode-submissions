/*class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Step 1: Build Adjacency List and Indegree Array
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        
        int[] indegree = new int[numCourses];

        // prerequisites[i] = [a, b] means b -> a (must take b before a)
        for (int[] req : prerequisites) {
            int course = req[0];
            int prereq = req[1];
            adj.get(prereq).add(course);
            indegree[course]++;
        }

        // Step 2: Push all courses with 0 prerequisites into the Queue
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 3: Process courses using BFS
        int completedCourses = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();
            completedCourses++;

            // Unlock downstream courses
            for (int neighbor : adj.get(current)) {
                indegree[neighbor]--;
                
                // If all prerequisites for neighbor are met
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        // Step 4: If completed count equals numCourses, no cycle exists
        return completedCourses == numCourses;
    }
}*/

class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int []indegree=new int[numCourses];

        Map<Integer, List<Integer>> map=new HashMap<>();
        for(int i=0;i<numCourses;i++){
            map.put(i, new ArrayList<>());
        }

        for(int [] preq:prerequisites){
            map.get(preq[1]).add(preq[0]);
            indegree[preq[0]]++;
        }

        Queue<Integer> q=new ArrayDeque<>();

        for(int i=0;i<indegree.length;i++){
            if(indegree[i]==0){
                q.offer(i);
            }
        }
        int num=0;
        while(!q.isEmpty()){
            int x= q.poll();
            num++;

            for(int p:map.get(x)){
                indegree[p]--;
                if(indegree[p]==0){
                    q.offer(p);
                }
            }
        }

        return num==numCourses;
    }
}
