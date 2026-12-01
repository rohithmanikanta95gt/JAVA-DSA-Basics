import java.util.*;

public class Main {
    public static void quickSort(int[] arr, int low, int high){
      if(low<high){
        int pivot = partition(arr, low, high);
        quickSort(arr, low, pivot-1);
        quickSort(arr, pivot+1, high);
      }
    }
    public static int partition(int[] arr, int low, int high){
      int pi = arr[high];
      int i = low-1;
      for(int j=low;j<high;j++){
        if(arr[j]<pi){
          i++;
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
        }
      }
      int tel = arr[i+1];
      arr[i+1] = arr[high];
      arr[high] = tel;

      return i+1;
    }
    public static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      int n = sc.nextInt();
      int arr[] = new int[n];
      for(int a=0;a<n;a++){
        arr[a] = sc.nextInt();
      }
      quickSort(arr, 0, n-1);
      for(int b=0;b<n;b++){
        System.out.print(arr[b]+" ");
      }
    }
}
