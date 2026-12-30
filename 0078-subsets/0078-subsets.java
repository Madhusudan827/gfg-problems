class Solution {
    public List<List<Integer>> subsets(int[] nums) {
      List<List<Integer>> res=new ArrayList<>();
   //  ArrayList<Integer> subset=new ArrayList<>();
     sets( 0, nums,0,new ArrayList <Integer>(),res);
     return res;
     
    }

    void sets(int i,int [] nums,int count,ArrayList<Integer> subset,List<List<Integer>> res){
         if(count==nums.length){
            res.add(new ArrayList(subset));
            return;
        }
        subset.add(nums[i]);
        sets( i+1,nums,count+1,subset,res);
        subset.remove(subset.size()-1);
        sets( i+1,nums,count+1, subset,res);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna