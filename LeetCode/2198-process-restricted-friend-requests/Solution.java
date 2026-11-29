class Solution {
    int p[];
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p=new int[n];
        for(int i=0;i<n;i++){
            p[i]=i;
        }
        boolean res[]=new boolean[requests.length];
        int idx=0;
        for(int []req:requests){
            res[idx++]=union(req[0],req[1],restrictions);
        }
        return res;
    }
    public int find(int x){
        if(p[x]==x)return x;
        return p[x]=find(p[x]);
    }
    public boolean union(int x,int y,int [][]r){
        int px=find(x);
        int py=find(y);
        if(px==py)return true;
        for(int res[]:r){
            if((find(res[0])==px && find(res[1])==py) || (find(res[1])==px && find(res[0])==py)){
                return false;
            }
        }
        p[px]=py;
        return true; 
    }
}