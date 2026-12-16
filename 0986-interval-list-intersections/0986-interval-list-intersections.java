class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> resList = new ArrayList<>();
        int n = firstList.length;
        int m = secondList.length;
        int i=0;
        int j=0;
        while(i<n && j<m){
            int ele1[] = firstList[i];
            int ele2[] = secondList[j];
            int range[] = new int[2];
            range[0] = Math.max(ele1[0],ele2[0]);
            range[1] = Math.min(ele1[1],ele2[1]);
            if(range[0]<=range[1])
                resList.add(range);
            if(ele1[1]<ele2[1])
                i++;
            else if(ele1[1]>ele2[1])
                j++;
            else{
                i++;
                j++;
            }
        }
        return resList.toArray(new int[0][]);
    }
}