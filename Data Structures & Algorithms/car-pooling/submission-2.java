class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        /*PriorityQueue<int []> pq= new PriorityQueue<>((a,b)->a[1]-b[1]);

        for(int []trip:trips){
            pq.offer(trip);
        }

        while(!pq.isEmpty()){

        }

        /*Map<Integer, Integer> map=new HashMap<>();
        for(int []trip:trips){
            for(int i=trip[1];i<trip[2];i++){
                if(map.containsKey(i) && map.get(i)+trip[0]>capacity){
                    return false;
                }
                map.put(i, map.getOrDefault(i,0)+trip[0]);
            }
        }

        return true;
        Works well but we need to decrease worst case time complexity*/
        int[] diff=new int[1001];
        for(int[] trip : trips)
        {
            int passengers=trip[0];
            int from=trip[1];
            int to=trip[2];

            for(int i=from;i<to;i++){
                if(diff[i]+passengers>capacity){
                    return false;
                }
                diff[i]+=passengers;
            }
        }
        return true;

    }
}

/*class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff=new int[1001];

        for(int[] trip : trips)
        {
            int passengers=trip[0];
            int from=trip[1];
            int to=trip[2];

            diff[from]+=passengers;
            diff[to]-=passengers;
        }
        
        int current=0;
        for(int i=0;i<=1000;i++)
        {
            current+=diff[i];
            if(current>capacity)
                return false;
        }
        return true;
    }
}*/