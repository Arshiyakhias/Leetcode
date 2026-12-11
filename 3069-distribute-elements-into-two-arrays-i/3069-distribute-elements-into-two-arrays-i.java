class Solution {
    public int[] resultArray(int[] nums) {
        List<Integer>arr1=new ArrayList<>();
        List<Integer>arr2=new ArrayList<>();
        arr1.add(nums[0]);
        arr2.add(nums[1]);
        int ind1=0;
        int ind2=0;
        for(int i=2;i<nums.length;i++){
            if(arr1.get(ind1)>arr2.get(ind2)){
                arr1.add(nums[i]);
                ind1++;
            }
            else{
                arr2.add(nums[i]);
                ind2++;
            }
        }
        int []ans;
        ans=new int[nums.length];
        int in=0;
        for(int i=0;i<arr1.size();i++){
            ans[in]=arr1.get(i);
            in++;
        }
        for(int i=0;i<arr2.size();i++){
            ans[in]=arr2.get(i);
            in++;
        }
        System.out.println(arr1);
        System.out.println(arr2);
        return ans;
    }
}