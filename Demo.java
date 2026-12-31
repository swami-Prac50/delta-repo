public class Demo{
    public static void main(String args[]){
        System.out.println(binSearch(new int[]{12,15,24,26,46,48,60,87,99}, 60));
    }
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
}