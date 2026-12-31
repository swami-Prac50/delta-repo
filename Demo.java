public class Demo{
    public static void main(String args[]){
        int arr[]={15,26,24,12,60,48,46,99,87};
        printArr(arr);
        selectionSort(arr);
        printArr(arr);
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
}
