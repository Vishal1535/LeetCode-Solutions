class Solution {
    public void rotate(int[][] arr) {
         for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        for(int i=0;i<arr.length;i++){
            int st=0,end=arr.length-1;
            while(st<end){
                // int arr[i][st]=arr[i][end];
                int temp=arr[i][st];
                arr[i][st]=arr[i][end];
                arr[i][end]=temp;
                st++;
                end--;

            }
        }
    }
}