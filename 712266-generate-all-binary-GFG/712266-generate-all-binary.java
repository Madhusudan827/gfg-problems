class Solution {
    public ArrayList<String> binstr(int n) {
       ArrayList<String> res=new ArrayList<>();
       btn(n,"",res);
       return res;
        
    }
     void btn(int n,String str,ArrayList<String> res){
         if(str.length()==n){
             res.add(str);
             return ;
         }
         
         btn(n,str+"0",res);
         btn(n,str+"1",res);
     }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna