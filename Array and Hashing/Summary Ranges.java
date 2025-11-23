class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> res = new ArrayList<>();
        if(nums.length==0)
            return res;
        if(nums.length==1)
        {
            res.add(String.valueOf(nums[0]));
            return res;
        }
        if(nums.length==2)
        {
            if(nums[0]+1==nums[1])
                res.add(String.valueOf(nums[0])+"->"+String.valueOf(nums[1]));
            else
            {
                res.add(String.valueOf(nums[0]));
                res.add(String.valueOf(nums[1]));
            }
            return res;
        }
        int i=0; int k=0;
        for(int j=1; j<nums.length;)
        {
            k=i;
            while(nums[i]+1==nums[j] && j<nums.length)
            {
                i=i+1; 
                if(j==nums.length-1)     break;
                j=j+1;            
            }
            if(k==i)
            {
                res.add(String.valueOf(nums[k]));
                if(j==nums.length-1 && i==j-1)
                {
                    res.add(String.valueOf(nums[j]));
                }
                i=i+1;                
                j=j+1; 
            }
            else
            {
                res.add(String.valueOf(nums[k])+"->"+String.valueOf(nums[i]));
                if(j==nums.length-1 && i==j-1)
                {
                    res.add(String.valueOf(nums[j]));
                    break;
                }
                i=j; 
                j=j+1; 
            }
        }
        return res;
    }
}
