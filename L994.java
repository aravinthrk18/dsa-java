//LEETCODE 994

//Rotting oranges
class Solution {
    public int orangesRotting(int[][] grid) {
        int fresh=0;
        int minutes=0;
        int row= grid.length;
        int cols=grid[0].length;

        Queue<int[]> q = new LinkedList<>();

        for(int i=0;i<row;i++){
            for(int j=0;j<cols;j++){
                if(grid[i][j]==1){
                    fresh++;
                }
                else if(grid[i][j]==2){
                       q.offer(new int[] {i,j}); 
                }
            }
        }

        int dir[][]={
            {-1,0},
            {1,0},
            {0,-1},
            {0,1}
        };
        while(!q.isEmpty() && fresh >0 ){
           
            int size=q.size();


            for(int i=0;i<size;i++){
            int[] pos=q.poll();
            int r=pos[0];
            int c=pos[1];

            for(int[] neighbours : dir){

                int nr=r+neighbours[0];
                int nc=c+neighbours[1];

                if(nr>=0 && nr<row && nc>=0 && nc<cols && grid[nr][nc]==1){
                    grid[nr][nc]=2;
                    q.offer(new int[]{nr,nc});
                    fresh--;
                }
                
            }
            }
             minutes++;
                            }
                           
        
        return fresh==0 ? minutes :-1;

    }
}
