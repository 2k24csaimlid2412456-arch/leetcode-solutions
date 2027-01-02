class Solution {
    public int secondHighest(String s) {
       int[] arr= new int[10];
       for(int i=0;i<s.length();i++){
        char ch= s.charAt(i);
        if (Character.isDigit(ch)) {
           arr[ch-'0']=1;
    }
       }
       int count =0;
     for(int i=9;i>=0;i--){
        if(arr[i]==1){
            count++;
            if(count==2){
                return i;
            }
        }
     }
     return -1;
    }
}