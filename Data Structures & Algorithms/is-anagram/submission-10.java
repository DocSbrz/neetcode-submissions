class Solution {

    private HashMap<Character, Integer> map;

    public boolean isAnagram(String s, String t) {
        map = new HashMap<Character, Integer>();
        for (int i = 0; i < s.length(); i++) {
            char target = s.charAt(i);
            if(!map.containsKey(target)) {
                map.put(target, 1);
            } else {
                map.put(target, map.get(target) + 1);
            }
        } 
        for (int i = 0; i < t.length(); i ++) {
            char target = t.charAt(i);
            if(!map.containsKey(target)) {
                return false;
            }
            map.put(target, map.get(target) - 1);
            if (map.get(target) == 0) {
                map.remove(target);
            }
        }
        if(map.keySet().size() == 0) {
            return true;
        }
        return false;
    }
}
