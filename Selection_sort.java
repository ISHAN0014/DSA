
import java.util.Scanner;

public class Selection_sort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("enter the no of elements in the array");
        n= scanner.nextInt();


        int[] arr = new int[n];

        System.out.print("enter the elements in the array: ");

        for(int i=0;i<n;i++){
            arr[i]= scanner.nextInt();
            
        }

         System.out.println("sorted elements in the array are: ");

        SelectionSort( arr, n);

        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }

       

        
    }
    static void SelectionSort(int[] arr,int n) {

        for(int i=0;i<=n-2;i++){
            int min=i;
            for(int j=i;j<=n-1;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
       
            
            
                    
            }
        
        
    }

