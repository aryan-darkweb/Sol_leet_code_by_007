class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int []arr = new int[101];

        List<Integer> list = new ArrayList<>();

        for(int n : bulbs){
            if(arr[n] == 0){
                arr[n] = 1;
            }else{
                arr[n] = 0;
            }
        }

        for(int i=0; i<101; i++){
            if(arr[i]==1){
                list.add(i);
            }
        }
        return list;
        
    }
}