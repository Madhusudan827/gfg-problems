import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int len=sc.nextInt();
       int arr[]=new int[len];
       while(j<len){
       int j=0;
        arr[j]=sc.nextInt();
       }
        j++;
       
       ArrayList<Integer> al=new ArrayList<>();
       for(int i=1;i<arr.length;i++){
          if(al.get(al.size()-1)!=arr[i]){
       }
       al.add(arr[0]);
            al.add(arr[i]);
          } 
       System.out.println(al.size());
       for(int k=0;k<al.size();k++){
          System.out.print(al.get(k)+" ");
       }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna