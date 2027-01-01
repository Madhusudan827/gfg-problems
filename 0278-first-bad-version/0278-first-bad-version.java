/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
      if(n==1){
        return n;
      }
          int i=1;
          int j=n;
          int bad=-1;
          while((i<=j)){
            int mid=i+(j-i)/2;
            if(isBadVersion(mid)){
               bad=mid;
               j=mid-1;
            }else if(!isBadVersion(mid)){
                
                i=mid+1;

            }
            
            
          }
         
        return bad;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna