class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> s=new Stack<>();
        ArrayList<Integer> List=new ArrayList<>();
        for(int i=0;i<operations.length;i++){
            char c=operations[i].charAt(0);
            if(c=='+'){
                  int j=List.size()-1;
                  int sum=0;
                  int k=1;
                  while(j>=0 && k<=2 ){
                     sum+=List.get(j);
                     k++;
                     j--;
                  }
                  List.add(sum);
              
            }else if(Character.isLetter(c)){
                if(c=='D'){
                    int value=List.get((List.size()-1) );
                  List.add(2*value);
                }else if(c=='C')
                 List.remove(List.size()-1);
            }else{
                int value=Integer.parseInt(operations[i]);
                List.add(value);
            }
        }
        System.out.println(List);
        int total=0;
        for(Integer ele:List)
                total+=ele;

        return total;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna