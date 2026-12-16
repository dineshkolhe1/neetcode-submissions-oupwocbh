class Solution {
    public int partitionString(String s) {
       HashSet<Integer>set = new HashSet<>();

       int res = 1;

        for(int c : s.toCharArray()){
            if(set.contains(c)){
                res++;
                set.clear();
            }
            set.add(c);
        }
        return res;
    }
}
