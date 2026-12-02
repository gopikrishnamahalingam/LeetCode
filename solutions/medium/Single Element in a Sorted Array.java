// Title: Single Element in a Sorted Array
            // Difficulty: Medium
            // Language: Java
            // Link: https://leetcode.com/problems/single-element-in-a-sorted-array/

            }else{
                if(mid !=0 && nums[mid] == nums[mid-1]){
                    low = mid+1;
                }else{
                    if(mid != nums.length-1 && (nums[mid] != nums[mid+1])){
                        return nums[mid];
                    }
                    high = mid-1;
                }
            }
        }
        return nums[low];
    }
}
