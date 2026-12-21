class Solution {
    public Boolean capacity (int[]weights, int days, int mid){
        int sum=0;
        int day=0;
        for(int i=0;i<weights.length;i++){
            sum=sum+weights[i];
            if(weights[i]>mid){
                return false;
            }
            if(sum>mid){
                sum=0;
                sum=weights[i];
                day++;

            }

        }
        if(sum!=0 && sum<=mid){
            day++;
        }
        System.out.println("sum"+sum);
        System.out.println("day"+day);
        System.out.println();
        if(day<=days){
            return true;
        }
        return false;
    }
    public int shipWithinDays(int[] weights, int days) {
        int left=1;
        int right=0;
        for(int i=0;i<weights.length;i++){
            right=right+weights[i];
        }
        System.out.println("left"+left);
        System.out.println("right"+right);
        while(left<=right){
            int mid=left+((right-left)/2);
            System.out.println("mid"+mid);
            Boolean flag= capacity (weights, days,mid);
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