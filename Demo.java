public class Demo{
    public static void main(String args[]){
        int arr[]={15,26,24,12,60,48,46,99,87};
        printArr(arr);
        quickSort(arr,0,arr.length-1);
        printArr(arr);
    }
    // O(n log n)
    private static void quickSort(int arr[], int si, int ei){
        if(si>=ei) return ;
        int piv=partition(arr,si, ei);
        quickSort(arr,si,piv-1);
        quickSort(arr, piv+1, ei);
    }
    // O(n log n)
    private static void mergeSort(int arr[],int si, int ei){
        if(si>=ei) return;
        int mid=(si+ei)/2;
        mergeSort(arr,si,mid);
        mergeSort(arr,mid+1,ei);
        merger(arr,si,mid,ei);
    }
    // O(n^2)
    private static void selectionSort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            int mini=i;
            for(int j=i+1; j<arr.length; j++){
                if(arr[j]<arr[mini]) mini=j;
            }
            int temp=arr[i];
            arr[i]=arr[mini];
            arr[mini]=temp;
        }
    }
    // O(n^2)
    private static void insertionSort(int arr[]){
        for(int i=1; i<arr.length; i++){
            int curr=arr[i];
            int prev=i-1;
            while(prev >=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }
    // O(n^2)
    private static void bblSort(int[] arr){
        for(int end=arr.length-1; end>0; end--){
            for(int strt=0; strt<end; strt++){
                if(arr[strt]>arr[end]){
                    int temp=arr[strt];
                    arr[strt]=arr[end];
                    arr[end]=temp;
                }
            }
        }
    }
    // O(log n)
    private static int binSearch(int[] arr, int key){
        int l=0;
        int r=arr.length-1;
        while(l<r){
            int mid=(l+r)/2;
            if(arr[mid] == key) return mid;
            else if(arr[mid]<key){
                l=mid+1;
            }else{
                r=mid-1;
            }
        }
        return -1;
    }
    private static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }System.out.println();
    }
    private static void merger(int arr[],int si,int mid, int ei){
        int temp[]= new int[(ei-si)+1];
        int li=si;
        int ri=mid+1;
        int k=0;
        while(li<=mid && ri<=ei){
            if(arr[li]<=arr[ri]){
                temp[k]=arr[li];
                li++;
            }else{
                temp[k]=arr[ri];
                ri++;
            }
            k++;
        }
        // Copy remaining from left half
        while(li<=mid){
            temp[k]=arr[li];
            k++;
            li++;
        }
        // copy remaining from right half
        while(ri<=ei){
            temp[k]=arr[ri];
            k++;
            ri++;
        }
        // put back on to original array in sorted order
        for(int i=0; i<temp.length; i++){
            arr[si+i]=temp[i];
        }
    }
    private static int partition(int[] arr,int si,int ei){
        int pivote=arr[ei];
        int k=si-1;
        for(int i=si; i<ei; i++){
            if(arr[i]<=pivote){
                k++;
                int temp=arr[k];
                arr[k]=arr[i];
                arr[i]=temp;
            }
        }
        k++;
        int temp=arr[k];
        arr[k]=arr[ei];
        arr[ei]=temp;
        return k;
    }
}
