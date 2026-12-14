class Solution {
    private ArrayList<Integer> nextSmaller(int [] heights,ArrayList<Integer> List){
        Stack<Integer> stack=new Stack<>();
        
        List.add(heights.length);
        stack.push(heights.length-1);
        for(int i=heights.length-2;i>=0;i--){
            int idx=i;
            while( !stack.isEmpty() && heights[stack.peek()]>=heights[idx]){
                stack.pop();
            }
            if(stack.isEmpty()){
               List.add(heights.length);
               stack.push(idx);
            }else{
                List.add(stack.peek());
                stack.push(idx);

            }
           

        }
         Collections.reverse(List);
            return List;
    }
    private ArrayList<Integer> prevSmaller(int [] heights,ArrayList<Integer> List){
        Stack<Integer> stack=new Stack<>();
        
        List.add(-1);
        stack.push(0);
        for(int i=1;i<heights.length;i++){
           int idx=i;
           while(!stack.isEmpty() && heights[stack.peek()]>=heights[idx]){
              stack.pop();
           }
           if(stack.isEmpty()){
                List.add(-1);
                stack.push(idx);
           }else{
                List.add(stack.peek());
                stack.push(idx);
           }
           

        }
       
            return List;
    }
    public int largestRectangleArea(int[] heights) {
            ArrayList<Integer> nextSmall=new ArrayList<>();
             ArrayList<Integer> prevSmall=new ArrayList<>();
           nextSmaller(heights,nextSmall);
           prevSmaller(heights,prevSmall);
         System.out.println( prevSmall);
         int maxRes=Integer.MIN_VALUE;
        for(int i=0;i<heights.length;i++){
           int oprn=heights[i]*(nextSmall.get(i)-prevSmall.get(i)-1);
           maxRes=Math.max(maxRes,oprn);

        }

        return maxRes;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna