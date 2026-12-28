class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        /*PriorityQueue<int []> pq= new PriorityQueue<>((a,b)->a[1]-b[1]);

        for(int []trip:trips){
            pq.offer(trip);
        }

        while(!pq.isEmpty()){

        }*/

        Map<Integer, Integer> map=new HashMap<>();
        for(int []trip:trips){
            for(int i=trip[1];i<trip[2];i++){
                if(map.containsKey(i) && map.get(i)+trip[0]>capacity){
                    return false;
                }
                map.put(i, map.getOrDefault(i,0)+trip[0]);
            }
        }

        return true;
    }
}