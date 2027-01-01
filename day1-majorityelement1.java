class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> f=new HashMap<>();
        int n=nums.length;
        int req=n/2;
        for(int i=0;i<n;i++){
            int a=nums[i];
            f.put(a,f.getOrDefault(a,0)+1);
        }
        for(int i=0;i<n;i++){
            int m=nums[i];
            if(f.get(m)>req){
                return(m);
            }
        }
        return -1;
    }
}
