public class dividenconquer {
    public static void mergesort(int arr[],int si,int ei){

        if(si>=ei){
            return;
        }
        //kaam
        int mid = si + (ei-si)/2;
        mergesort(arr, si, mid); //left part
        mergesort(arr, mid+1, ei); //right part
        merge(arr,si,mid,ei);
    
    }
    public static void merge(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i = si; // iterator for left;
        int j = mid+1; //iterator for right
        int k = 0; //iterator for temp arr

        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++; 
            }else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        //left part
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        //right part
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //copy to the original arr
        for(k=0,i=si;k<=temp.length;k++,i++){
            arr[i]=temp[k];
        }

    }

    public static void printArr(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }

    public static void quicksort(int arr[],int si,int ei){

        if(si>=ei){
            return ;
        }
        //last element
       // int pidx = partition(arr,si,ei);
       // quicksort(arr, si, pidx-1); //leftpart
       // quicksort(arr, pidx+1, ei); //right

    }

    public static int partition(int arr[],int si,int ei){
        int pivot = arr[ei];
        int i = si-1; // to make space smaller than pivot

        for(int j =si;j<ei;j++){
            if(arr[j]<=pivot){
                i++;
                //swap
                int temp = arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei]=arr[i]; //pivot = arr[i] nhi likhna hai becoz arr is only call by reference not variable 
        arr[i]=temp;
        return i;
    }

    public static int rotatedarray(int arr[],int target,int si,int ei){

        //base case
        if(si>ei){
            return -1;
        }
        //kam
        int mid = si + (ei-si)/2;

        //case found
        if(arr[mid]==target){
            return mid;
        }
        //mid on l1
        if(arr[si]<=arr[mid]){
            //case a: left
            if(arr[si]<=target && target <=arr[mid]){
                return rotatedarray(arr, target, si, mid);
            }
            else{
                //case b :right 
                return rotatedarray(arr,target,mid+1,ei);
            }
        }
        //mid on l2
        else{
            //case c- right of l2
            if(arr[mid]<=target && target<=arr[ei]){
                return rotatedarray(arr, target, mid+1, ei);
            }
            else{
                return rotatedarray(arr, target, si, mid-1);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {6,3,9,5,2,8};
        int target = 2;
        int targetidx = rotatedarray(arr,target,0,arr.length-1);
        // quicksort(arr, 0, arr.length-1);
        //printArr(arr);
        System.err.println(targetidx);
    }
}

