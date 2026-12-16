package divideandconquer;

public class DividenConquer {
    public static int searchSortedRoated(int arr[],int target,int si,int ei){
        //base case
        if(si>ei){
            return -1;
        }
        //kam
        int mid = si+(ei-si)/2;

        //case Found
        if(arr[mid]==target){
            return mid;
        }
        //mid on line 1
        if(arr[si]<=arr[mid]){
            //case a:left part
            if(arr[si]<=target && target<=arr[mid]){
             return searchSortedRoated(arr,target,si, mid-1);
            }
            else{
                //case b :right part
                return searchSortedRoated(arr,target,mid+1,ei);
            }
        }
            //mid on line 2
            else{
            //case c:left part
            if(arr[mid]<=target && target<=arr[ei]){
             return searchSortedRoated(arr,target,ei, mid+1);
            }
                 else{
                    //case d:right part
                    return searchSortedRoated(arr,target,mid-1,si);
                }
            }
        }
        






//  public static void printArr(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void quickSort(int arr[],int si,int ei){
//         //base case
//         if(si>=ei){
//             return;
//         }
//         //last element as pivot
//         int pidx =partion(arr,si,ei);
//         quickSort(arr,si,pidx-1);//left part
//         quickSort(arr,pidx+1,ei);//right part
//     }
//     public static int partion(int arr[],int si ,int ei){
//         int pivot = arr[ei];
//         int i = si-1;//to make place for elements smaller than pivot
//         for(int j=si;j<ei;j++ ){
//             if(arr[j]<=pivot){
//                 i++;
//                 //swap 
//                 int temp = arr[j];
//                 arr[j]=arr[i];
//                 arr[i]= temp;
//             }
//         }
//         //place pivot at right place
//         i++;
//         int temp = pivot;
//         arr[ei]=arr[i];
//         arr[i]=temp;
//         return i;
//     }

//  public static void mergeSort(int arr[],int si,int ei){
//         //base case
//         if(si>=ei){
//             return;
//         }
//         //kam
//         int mid=si+(ei-si)/2;//(si+ei)/2
//         mergeSort(arr,si,mid);//left part
//         mergeSort(arr,mid+1,ei);//right part
//         merge(arr,si,mid,ei);


//     }
//     //merge method to merge the sorted parts
    
//     public static void merge(int arr[],int si,int mid,int ei){
        
//         int temp[]= new int[ei-si+1];
//         int i = si;//iterator for left part
//         int j = mid+1;//iterator for right part
//         int k = 0;//iterator for temp array
//         while(i<=mid && j<=ei){
//             if(arr[i]<arr[j]){
//                 temp[k]= arr[i];
//                 i++;
                
//             }else{
//                 temp[k]= arr[j];
//                 j++;
//             }
//             k++;
//         }// for leftover element of 1st sorted part
//         while(i<=mid){
//             temp[k++]=arr[i++];
//         }
//         //for leftover element of 2nd sorted part
//         while(j<=ei){
//             temp[k++]=arr[j++];
//         }
//         //copy temp to original array
//         for(k=0,i=si;k<temp.length;k++,i++){
//             arr[i]=temp[k];
//         }
//     }
     public static void main (String args[]){
         int arr[] ={4,5,6,7,0,1,2};
         int target = 2;
         int result = searchSortedRoated(arr,target,0,arr.length-1);
         System.out.println("Index of target element: " + result);
         
      //  quickSort(arr,0,arr.length-1);
    //    printArr(arr);
    }
}

    
    

