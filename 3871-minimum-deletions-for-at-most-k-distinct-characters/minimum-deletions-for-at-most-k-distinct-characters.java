class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character,Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        for(int val: map.values()){
            pq.add(val);
        }

        int n =  map.size();
        int del = 0;

        for(int i=1; i<=n-k; i++){
            del += pq.poll();

        }
        return del;
    }
}