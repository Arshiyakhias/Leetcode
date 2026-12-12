class Solution {
    private void traversal(int start,HashSet<Integer>visited,List<Integer>ans,HashMap<Integer,List<Integer>>map){
        ans.add(start);
        visited.add(start);
        List<Integer>neighbour=map.get(start);
        for(int i=0;i<neighbour.size();i++){
            if(!visited.contains(neighbour.get(i))){
                traversal(neighbour.get(i),visited,ans,map);
            }
        }
    }
    public int[] restoreArray(int[][] adjacentPairs) {
        HashMap<Integer, List<Integer>>map=new HashMap<>();
        for(int[]sing:adjacentPairs){
            if(map.containsKey(sing[0])){
                List<Integer>a=map.get(sing[0]);
                a.add(sing[1]);
            }
            else{
                List<Integer>a=new ArrayList<>();
                a.add(sing[1]);
                map.put(sing[0],a);
            }

            if(map.containsKey(sing[1])){
                List<Integer>a=map.get(sing[1]);
                a.add(sing[0]);
            }
            else{
                List<Integer>a=new ArrayList<>();
                a.add(sing[0]);
                map.put(sing[1],a);
            }
        }

        int start=0;
        List<Integer>ky=new ArrayList<>(map.keySet());
        for(int i=0;i<ky.size();i++){
            List<Integer>fin=map.get(ky.get(i));
            if(fin.size()==1){
                start=ky.get(i);
                break;
            }
        }
        HashSet<Integer>visited=new HashSet<>();
        List<Integer>ans=new ArrayList<>();
        traversal(start,visited,ans,map);
        System.out.println(ans);
        int[]ans1;
        ans1= new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            ans1[i]=ans.get(i);
        }
        return ans1;
    }
}