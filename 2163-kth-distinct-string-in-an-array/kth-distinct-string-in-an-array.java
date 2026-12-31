import java.util.HashMap;
import java.util.*;
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n= arr.length;
        String result;
        HashMap<String,Integer> count =new HashMap<>();
        for(String s:arr){
        count.put(s,count.getOrDefault(s,0)+1);    
        }
        int number_distinct=0;
        for(int i=0;i<n;i++){
            if(count.get(arr[i])==1){
                number_distinct++;
            }
            if(number_distinct==k){
                result=arr[i];
                return result;
            }
        }
        return "";
    }
}