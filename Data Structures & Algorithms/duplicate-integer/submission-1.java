class Solution {

    private HashMap<Integer, Integer> duplicateCheckMap;

    public boolean hasDuplicate(int[] nums) {
        duplicateCheckMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < nums.length; i++) {
            if(duplicateCheckMap.containsKey(nums[i])) {
                return true;
            }
            duplicateCheckMap.put(nums[i], 0);
        }
        return false;
    }
}