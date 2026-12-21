class Solution {
    public Boolean find(int[]nums, int threshold,int mid){
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum=sum+(int)Math.ceil((double)nums[i]/mid);
        }
        if(sum<=threshold){
            return true;
        }
        return false;

    }
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1;
        int right = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++) {
            right=Math.max(nums[i],right);
        }
        System.out.println(right);
        while(left<=right){
            int mid=left+((right-left)/2);
            Boolean flag=find(nums,threshold, mid);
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