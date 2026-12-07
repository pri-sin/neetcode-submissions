/*public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)->map.get(a)-map.get(b));

        for(int key:map.keySet()){
            pq.offer(key);

            if(pq.size()>k){
                pq.poll();
            }
        }

        int res[]=new int[k];

        for(int i=0;i<k;i++){
            res[i]=pq.poll();
        }

        return res;
    }
}*/

public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map=new HashMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<int []> pq=new PriorityQueue<>((a,b)->a[1]-b[1]);

        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            pq.offer(new int[]{entry.getKey(), entry.getValue()});
            if(pq.size()>k){
                pq.poll();
            }
        }

        int res[]=new int[k];
        for(int i=0;i<k;i++){
            res[i]=pq.poll()[0];
        }
        return res;
    }
}



/*public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Count the frequency of each element
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Step 2: Create buckets where index represents the frequency
        // Size is nums.length + 1 to account for index equal to nums.length
        List<Integer>[] bucket = new List[nums.length + 1];
        
        for (int key : countMap.keySet()) {
            int frequency = countMap.get(key);
            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(key);
        }

        // Step 3: Accumulate the top k frequent elements from right to left
        int[] result = new int[k];
        int index = 0;

        for (int pos = bucket.length - 1; pos >= 0 && index < k; pos--) {
            if (bucket[pos] != null) {
                for (int num : bucket[pos]) {
                    result[index++] = num;
                    if (index == k) {
                        return result;
                    }
                }
            }
        }
        
        return result;
    }
}

*/


/*public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Count the frequency of each element
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Pair> q=new PriorityQueue<>((a,b)->b.count-a.count);

        for(Map.Entry<Integer, Integer> entry:countMap.entrySet()){
            q.offer(new Pair(entry.getKey(), entry.getValue()));
        }
        
        int[] res=new int[k];

        for(int i=0;i<k;i++){
            res[i]=q.poll().num;
        }

        return res;
    }
}

class Pair{
    int num;
    int count;

    public Pair(int num, int count){
        this.num=num;
        this.count=count;
    }
}

/*
import java.util.*;

public class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        // Min-heap ordering elements by frequency
        PriorityQueue<Integer> heap = new PriorityQueue<>(
            (a, b) -> countMap.get(a) - countMap.get(b)
        );

        for (int key : countMap.keySet()) {
            heap.offer(key);
            if (heap.size() > k) {
                heap.poll(); // Remove least frequent element
            }
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = heap.poll();
        }
        return res;
    }
}*/