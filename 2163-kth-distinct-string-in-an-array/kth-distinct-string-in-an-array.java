class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for(String s : arr){
            map.put(s, map.getOrDefault(s, 0)+1);
        }

        int count = 0;
        List<String> res = new ArrayList<>();

        for(String s : arr){
            if(map.get(s) == 1){
                count++;
                res.add(s);
            }
        }

        if(count<k){
            return "";
        }else{
            return res.get(k-1);

        }
    }
}