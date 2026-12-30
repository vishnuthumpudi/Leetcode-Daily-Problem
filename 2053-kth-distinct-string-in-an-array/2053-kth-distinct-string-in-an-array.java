class Solution {
    public String kthDistinct(String[] arr, int k) {
        
        Map<String,Integer>count=new HashMap<>();
// count the frequnencies...
        for(String s:arr)count.merge(s,1,Integer::sum); //first occurence is 1, nxt occurence increase by 1...
//finding the kth distinct string...
        for(String s:arr){
            if(count.get(s)==1 &&--k==0){
                return s;
            }    
        }
//if not found
        return "";
    }
}