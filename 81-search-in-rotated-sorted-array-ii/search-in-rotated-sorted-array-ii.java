class Solution {
    public boolean search(int[] nums, int target) {
        if (nums.length == 0){
             return false;
        }
        int pivot=findpivot(nums);
        if(pivot == -1){
            return BinarySearch(nums,target,0,nums.length-1); 
        }
        if(nums[pivot] == target){
            return true;
        }
        if(target >= nums[0]){
            return BinarySearch(nums,target,0,pivot);
        }
        return BinarySearch(nums,target,pivot+1,nums.length-1);
    }


        static boolean BinarySearch(int[] nums, int target,int start, int end){
            while(start<=end){
                int mid=(start+end)/2;
                if(target > nums[mid]){
                    start=mid+1;
                }
                else if(target < nums[mid]){
                    end=mid-1;
                }
                else{
                    return true;
                }
            }
            return false;
        }
        static int findpivot(int[] nums){
            int start=0;
            int end=nums.length-1;
            while(start<=end){
                int mid=(start+end)/2;
                if(mid < nums.length-1 && nums[mid] > nums[mid+1]){
                    return mid;
                }
                else if(mid > start && nums[mid] < nums[mid-1]){
                    return mid-1;
                }
                if(nums[start] == nums[mid] && nums[mid] == nums[end]){
                    if(start < end && nums[start] > nums[start+1]){
                        return start;
                    }
                    start++;
                    if(start < end && nums[end] < nums[end-1]){
                        return end-1;
                    }
                    end--;
                    continue;
                }
                if(nums[start] <= nums[mid]){
                    start=mid+1;
                }
                else{
                    end=mid-1;
                }
            }
            return -1;
        }
}