//LEETCODE 733
//FLOOD FILL

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
       
       int rows=image.length;
       int cols=image[0].length;
        int originalColor = image[sr][sc];
        if (originalColor == color) {
            return image;
        }


       Queue<int[]> q = new LinkedList<>();

       q.offer(new int[]{sr,sc});

        int[][] directions ={
            {-1,0},
            {1,0},
            {0,-1},
            {0,1}
        };
          image[sr][sc] = color;
       while(!q.isEmpty()){

            int[] current=q.poll();
            int r=current[0];
            int c=current[1];

            for(int[] dir  : directions){
               int nr=r+dir[0];
               int nc=c+dir[1];

               if(nr>=0 && nr<rows && nc>=0 && nc<cols && image[nr][nc]==originalColor){
                image[nr][nc]=color;

                q.offer(new int[]{nr, nc});
               }
            }

       }
        return image;
        
    }
}
