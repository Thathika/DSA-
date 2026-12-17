class Solution {
    public void rotate(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix.length;j++){
                int t=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=t;
            }
        }
        for(int i=0;i<matrix.length;i++){
            int left=0;
            int rigth=matrix[i].length-1;
            while(left<rigth){
                int l=matrix[i][left];
                matrix[i][left]=matrix[i][rigth];
                matrix[i][rigth]=l;
                left++;
                rigth--;
            }
        }
        
    }
}