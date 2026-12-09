/*class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int res[]=new int[temperatures.length];
        Stack<Integer> s=new Stack<>();

        for(int i=0;i<temperatures.length;i++){
            while(!s.isEmpty() && temperatures[s.peek()]<temperatures[i]){
                res[s.peek()]=i-s.peek();
                s.pop();
            }
            s.push(i);
        }
        return res;
    }
}*/

class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;
         Stack<Integer> stack=new Stack<>();
        int []res=new int[n];
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperatures[stack.peek()]<temperatures[i]){
                int x=stack.pop();
                res[x]=i-x;
            }

            stack.push(i);
        }

        return res;
    }
}
