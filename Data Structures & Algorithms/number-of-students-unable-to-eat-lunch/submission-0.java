class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q=new ArrayDeque<>();

        for(int student:students){
            q.offer(student);
        }

        int i=0;
        int count=0;;
        while(i<sandwiches.length){
            if(q.peek()==sandwiches[i]){
                count=0;
                q.poll();
                i++;
            }else{
                if(count==q.size()) break;
                count++;
                q.offer(q.poll());
            }
        }

        return count;
    }
}