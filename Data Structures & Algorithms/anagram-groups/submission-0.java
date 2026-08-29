class Solution {

    private HashMap<String, List<String>> grouper;

    public Solution() {
        grouper = new HashMap<String, List<String>>();
    }

    public List<List<String>> groupAnagrams(HashMap<String, List<String>> anagrams) {
        List<List<String>> returnValue = new ArrayList<List<String>>();
        for (Map.Entry<String, List<String>> entry : grouper.entrySet()) {
            returnValue.add(entry.getValue());
        }
        return returnValue;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        for (int i = 0; i < strs.length; i++) {
            char[] charsVersion = strs[i].toCharArray();
            Arrays.sort(charsVersion);
            String entryKey = new String(charsVersion);
            if(!grouper.containsKey(entryKey)) {
                grouper.put(entryKey, new ArrayList<>(List.of(strs[i])));
            } else {
                grouper.get(entryKey).add(strs[i]);
            }
        }
        return groupAnagrams(grouper);
    }
}
