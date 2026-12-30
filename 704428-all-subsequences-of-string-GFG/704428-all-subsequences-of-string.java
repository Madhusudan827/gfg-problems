class Solution {
    public List<String> powerSet(String s) {
        ArrayList<String> res=new ArrayList<>();
        subSequence(0,s,"",0,res);
         Collections.sort(res);
        return res;
        
        
    }
    void subSequence(int i,String s,String str,int count,ArrayList<String>res){
        if(count==s.length()){
          res.add(str);
            return ;
        }   
        
        subSequence(i+1,s,str+s.charAt(i),count+1,res);
         subSequence(i+1,s,str,count+1,res);
        
        
    }
    
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna