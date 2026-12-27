class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<n; i++){
            if(st.isEmpty())
                st.push(asteroids[i]);
            else{
                while(!st.isEmpty() && st.peek()>0 && asteroids[i]<0 && Math.abs(st.peek())<Math.abs(asteroids[i]))
                    st.pop();
                if(!st.isEmpty() && st.peek()>0 && asteroids[i]<0 && Math.abs(st.peek())>Math.abs(asteroids[i]))
                    continue;
                else if(!st.isEmpty() && st.peek()>0 && asteroids[i]<0 && Math.abs(st.peek())==Math.abs(asteroids[i]))
                    st.pop();
                else
                    st.push(asteroids[i]);
            }
            
        }
        int s = st.size();
        int[] arr = new int[s];
        for(int i=s-1; i>=0; i--){
            arr[i] = st.pop();
        }
        return arr;
    }
}