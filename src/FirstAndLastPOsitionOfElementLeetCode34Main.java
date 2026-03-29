public class FirstAndLastPOsitionOfElementLeetCode34Main {
    public static void main(String[] args) {
        int nums[]={5,7,7,7,7,8,8,10};
        int target=11;
        int[]position=search(nums,target);

        System.out.println("First and Last Position of "+target+" is "+position[0]+" and "+position[1]);
    }
    private static int[] search(int[] nums,int target){
        int start= findFirstAndLastPosition(nums,target,true);
        int end = findFirstAndLastPosition(nums,target,false);
        return new int[]{start,end};
    }

    private static int findFirstAndLastPosition(int[] nums, int target,boolean isFirst) {
        int start=0;
        int end=nums.length-1;
        int ans=-1;
        while(start<=end){
            int middle=start+(end-start)/2;
            if(nums[middle]==target){
                ans=middle;
              if(isFirst){
                  end=middle-1;
              }else{
                  start=middle+1;
              }
            }else{
                if(target>nums[middle]){
                    start=middle+1;
                }else{
                    end=middle-1;
                }
            }
        }
        return ans;
    }


}
