class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> res=new ArrayList<>();
        brackets(n,"",0,0,res);
        return res;
    }
    void brackets(int n,String s,int cb,int ob,ArrayList<String> res){
        if(s.length()==2*n){
            res.add(s);
            return ;
        }

        if(cb>ob){
            brackets(n,s+")",cb,ob+1,res);
        }
        if(cb<n){
            brackets(n,s+"(",cb+1,ob,res);
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna