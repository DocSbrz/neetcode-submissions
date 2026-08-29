class Solution {

    private HashMap<Character, Integer> charCounter;


    public void printMap(HashMap<Character, Integer> map) {
        map.forEach((key, value) -> System.out.println(key + " : " + value));   
        System.out.println("------------");
    }

    public Solution() {
        charCounter = new HashMap<Character, Integer>();
    }

    public boolean isAnagram(String s, String t) {
        if(s == null || s.length() == 0 || t == null || t.length() == 0 || s.length() != t.length()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ithChar = s.charAt(i);
            if(charCounter.containsKey(ithChar)) {
                charCounter.put(ithChar, charCounter.get(ithChar) + 1);
            } else {
                charCounter.put(ithChar, 1);
            }
        }
        for (int i = 0; i < t.length(); i++) {
            char ithChar = t.charAt(i);
            if(charCounter.containsKey(ithChar)) {
                charCounter.put(ithChar, charCounter.get(ithChar) - 1);
            } else {
                return false;
            }
            if(charCounter.get(ithChar) < 0) {
                return false;
            }
        }
        return true;
    }
}
