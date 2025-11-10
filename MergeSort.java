import java.util.Arrays;
import java.util.Scanner;

public class MergeSort {
    public static void mergesort(int[] arr,int left,int right){
        if(left<right){
            int mid = (left+right)/2;
            mergesort(arr, left, mid);
            mergesort(arr, mid+1, right);
            merge(arr,left,mid,right);
        }
    }

    public static void merge(int[] arr, int left,int mid,int right){
        int n1 = mid-left+1;
        int n2 = right-mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for(int i = 0;i<n1;i++) L[i] = arr[i+left];
        for(int j=0;j<n2;j++) R[j]=arr[j+mid+1];

       int i = 0,j=0,k=left;

       while(i<n1&&j<n2){
        if(L[i]<R[j]) arr[k++] = L[i++];
        else arr[k++] = R[j++];
       }
       while(i<n1) arr[k++] = L[i++];
       while(j<n2) arr[k++] = R[j++];


    }
    public static void heapify(int[] arr,int n,int i){
        int largest  = i;
        int left = i*2+1;
        int right = i*2+2;

        if(left<n && arr[left]>arr[largest]) largest = left;
        if(right<n && arr[right]>arr[largest]) largest = right;
        if (largest!=i){
            int temp = arr[largest];
            arr[largest] = arr[i];
            arr[i] = temp;

            heapify(arr, n, largest);
        }

    }
    public static void heapsort(int[] arr){
        int n = arr.length;

        for(int i=n/2-1;i>=0;i--) heapify(arr,n,i);

        for(int i= n-1;i>0;i--){
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("number n:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++) arr[i] = sc.nextInt();

        // mergesort(arr,0,n-1);
        heapsort(arr);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}
