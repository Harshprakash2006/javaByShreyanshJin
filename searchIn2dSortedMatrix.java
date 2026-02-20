import java.util.*;
class searchIn2dSortedMatrix {
   public static void main(String args[]) {
int arr[][]={
        {1,2,3,4,5},
        {6,7,8,9,10}
};
       System.out.println(Arrays.toString(searchMatrix(arr,4)));
    }
    static int[] binarysearch(int[] []arr,int row,int cStart,int cEnd,int target){
   while(cStart<=cEnd){
       int mid=cStart+(cEnd-cStart)/2;
       if(arr[row][mid]==target){
           return new int[]{row,mid};
       }
       if(arr[row][cStart]<target){
         cStart=mid+1;
       }
       else{
         cEnd=mid-1;
   }

    }
        return new int[]{-1,-1};
    }
    static int[] searchMatrix(int[][] matrix, int target) {
       int row=matrix.length;
       int col=matrix[0].length;//be cautious over here,matrix may be empty
        if (row == 1) {
return binarysearch(matrix,0,0,col-1,target);

        }

        int rStart=0;
        int rEnd=row-1;
        int cMid=col/2;
        //run the loop till 2 rows are remaining
       while(rStart<=rEnd){
           //while this is ttrue it willl have more than 2
           int mid=rStart+(rEnd-rStart)/2;
           if(target==matrix[mid][cMid]){
               return new int[]{rStart,mid};
           }
           if(target>matrix[mid][cMid]){
               rStart=mid;
           }
           else{
               rEnd=mid;
           }
           //now we have two rows
           //check whether the target is in the col of 2 row
           if(target==matrix[rStart][cMid]){
               return new int[]{rStart,mid};
           }
           if(target<matrix[rStart+1][cMid]){
               return new int[]{rStart+1,mid};
           }
           //search in 1st half
           if (target <=matrix[rStart][cMid-1]){
               return binarysearch(matrix,rStart,0,cMid-1,target);
           }
           //search in 2nd half
           if (target>matrix[rStart][cMid+1]&& target<=matrix[rStart][col-1])
           {
               return  binarysearch(matrix,rStart,cMid+1,col-1,target);
           }
           //search in 3rd half
           if(target<=matrix[rStart+1][cMid-1]){
               return  binarysearch(matrix,rStart+1,0,cMid-1,target);
           }
           //search in 4th half
           else{
               return  binarysearch(matrix,rStart+1,0,cMid+1,target);
           }



       }
        return new int[]{-1,-1};
    }
}
