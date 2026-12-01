import java.util.Scanner;
public class Main{
  public static void mergSort(int[] arr, int l, int r){
    if(l<r){
      int mid = (l+r)/2;
      mergSort(arr, l, mid);
      mergSort(arr, mid+1, r);

      merg(arr, l, mid, r);
    }
  }
  public static void merg(int[] arr, int l, int mid, int r){
    int n1 = mid-l+1;
    int n2 = r-mid;
    int larr[] = new int[n1];
    int rarr[] = new int[n2];

    for(int x=0;x<n1;x++){
      larr[x] = arr[l+x];
    }
    for(int y=0;y<n2;y++){
      rarr[y] = arr[mid+1+y];
    }

    int i = 0;
    int j = 0;
    int k = l;
    while(i<n1 && j<n2){
      if(larr[i]<=rarr[j]){
        arr[k] = larr[i];
        i++;
      }
      else{
        arr[k] = rarr[j];
        j++;
      }
      k++;
    }
    while(i<n1){
      arr[k] = larr[i];
      i++;
      k++;
    }
    while(j<n2){
      arr[k] = rarr[j];
      j++;
      k++;
    }
  }
  public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    int n =sc.nextInt();
    int arr[] = new int[n];
    for(int a=0;a<n;a++){
      arr[a] = sc.nextInt();
    }
    mergSort(arr, 0, n-1);
    for(int b=0;b<n;b++){
      System.out.print(arr[b]+" ");
    }
  }
}
