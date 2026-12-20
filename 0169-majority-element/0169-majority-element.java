class Solution {
    public int majorityElement(int[] nums) {
        /*
        // Boyer–Moore Majority Vote Algorithm
        int candidate = 0;
        int count = 0;

        for(int num : nums){
            if(count == 0){
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
        */

        /*
        // Frequency Count
        Map<Integer, Integer> count = new HashMap<>();
        int majorityThreshold = nums.length / 2;

        for(int num : nums){
            int currentCount = count.getOrDefault(num, 0) + 1;
            count.put(num, currentCount);

            if(currentCount > majorityThreshold)
                return num;
        }
        return -1;
        */
        Arrays.sort(nums);
        return nums[nums.length / 2];

    }
}