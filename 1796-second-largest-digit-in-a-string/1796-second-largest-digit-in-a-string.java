class Solution {
    public int secondHighest(String s) {

        int n= s.length();
        List<Integer> list= new ArrayList<>();
        for(int i=0;i<n;i++){
            char ch= s.charAt(i);

            if(Character.isDigit(ch)){
                list.add(ch-'0');
            }
        }

            TreeSet<Integer> set= new TreeSet<>(list);

            if(set.size()<2){
                return -1;
            }
            

            set.pollLast();
        

        return set.last();
    }
}
