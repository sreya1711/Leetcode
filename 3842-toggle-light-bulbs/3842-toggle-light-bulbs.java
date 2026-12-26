class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
         boolean[]  status=new boolean[101];
         for(int num:bulbs){
            status[num]=!status[num];
        }
        List<Integer> result=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(status[i]){
                result.add(i);
            }
        
        }
        return result;
    }
}