class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if (nums == null || nums.length == 0 || k == 0)
        return new int[] {};

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
           // if (map.containsKey(nums[i])){
                map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            //}
            //map.put(nums[i], 0);
        }

        List<Integer> list = new ArrayList<>(map.keySet());

        list.sort((a, b) -> map.get(b) - map.get(a));

        int[] result = new int[k];

        for (int i = 0; i < result.length; i++) {
            result[i] = list.get(i);
        }

        return result;
        
    }
}
