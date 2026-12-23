class Solution {
    public String[] findRelativeRanks(int[] score) {
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for(int n: score){
            q.offer(n);
        }
        Map<Integer, String> map = new HashMap<>();
        while(!q.isEmpty()){
           int n = q.poll();
           int size = q.size()+1;

            if(size==3)
            map.put(n, "Bronze Medal");
            else if(size==2)
            map.put(n, "Silver Medal");
            else if(size==1)
            map.put(n, "Gold Medal");

            else{
            String s = String.valueOf(size);
            map.put(n, s);
            }
           
        }

        String[] answer = new String[score.length];

        for(int i =0; i< score.length; i++){
            String k = map.get(score[i]);
            answer[i] = k;
        }
        return answer;
    }
}