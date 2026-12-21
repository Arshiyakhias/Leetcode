class Solution {
    public Boolean check(int[]bloomDay,int m,int k, int val){
        int count=0;
        int boq=0;
        for(int i=0;i<bloomDay.length;i++){
            if(bloomDay[i]<=val){
                count++;
            }
            else{
                boq=boq+(count/k);
                count=0;
            }

        }
        
        boq=boq+(count/k);
      
        if(boq>=m){
            return true;
        }
        return false;

    }
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)m*k>bloomDay.length){
            return -1;
        }
        
        
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<bloomDay.length;i++){
            min=Math.min(min,bloomDay[i]);
            max=Math.max(max,bloomDay[i]);


        }
       
        
       if(max==min){
        return max;
    }


        int left=min;
        int right=max;
        while(left<=right){
            int mid=left+((right-left)/2);
         
           
            Boolean flag=check(bloomDay,m,k,mid);
        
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