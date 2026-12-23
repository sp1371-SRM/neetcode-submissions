class Solution {
    public int[] twoSum(int[] nums, int target) {
        int index = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int num : nums){
            int complement = target - num;
            if (map.containsKey(complement)){
                return new int[]{map.get(complement),index};
            }
            else {
                map.put(num,index);
            }
            index++;
            }
        return new int[]{};
        }

    }

