class Solution {
    int first(int[] nums,int target){
        int l=0; int r=nums.length-1; int pos=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                pos = mid;
                r= mid-1;
            }
            else if(nums[mid]<target)
                l=mid+1;
            else
                r=mid-1;
        }
        return pos;
    }

    int last(int[] nums, int target){
        int l=0; int r=nums.length-1; int pos=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            if(nums[mid]==target){
                pos = mid;
                l= mid+1;
            }
            else if (nums[mid]>target)
                r=mid-1;
            else
                l=mid+1;
        }
        return pos;
    }

    public int[] searchRange(int[] nums, int target) {
        int res[] = {-1, -1};
        if(nums.length==0)
            return res;
        res[0] = first(nums, target);
        res[1] = last(nums, target);
        return res;
    }
}
