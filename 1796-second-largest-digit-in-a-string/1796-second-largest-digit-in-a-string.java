class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set=new TreeSet<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int i=ch-'0';
                set.add(i);
            }
        }
        set.pollLast();
        return set.size()>0 ? set.last() : -1;
    }
}