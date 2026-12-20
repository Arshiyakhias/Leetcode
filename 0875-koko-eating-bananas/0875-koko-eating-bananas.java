class Solution {
    public Boolean find_dur(int[]piles,int mid, int h){
        int sum=0;
        for(int i=0;i<piles.length;i++){
      
            sum=sum+(int)Math.ceil((double)piles[i]/mid);
            if(sum>h){
            
            return false;
        }
      
        }
        
        return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int max=Integer.MIN_VALUE;

        for(int i=0;i<piles.length;i++){
            max=Math.max(max,piles[i]);
        }
       
        int left=1;
        int right=max;
        while(left<=right){
            int mid=left+((right-left)/2);
            Boolean flag=find_dur(piles,mid,h);
            if(flag==true){
                right=mid-1;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}