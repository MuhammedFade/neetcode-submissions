class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null){
            return new ArrayList<>();
        }


        Map<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            char[] c = strs[i].toCharArray();
            Arrays.sort(c);
            String sortedWord = new String(c);

            if(!map.containsKey(sortedWord)){
                map.put(sortedWord, new ArrayList<>());

            }
            map.get(sortedWord).add(strs[i]);
        }

        return new ArrayList<>(map.values());
        
    }
}
