class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) {
            return false;
        }

        Map<Character, Integer> charToWord = new HashMap<>();
        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (charToWord.containsKey(c)) {
                if (!words[charToWord.get(c)].equals(w)) {
                    return false;
                }
            } else {
                for (Map.Entry<Character, Integer> entry : charToWord.entrySet()) {
                    if (words[entry.getValue()].equals(w)) {
                        return false;
                    }
                }
                charToWord.put(c, i);
            }
        }
        return true;
    }
}