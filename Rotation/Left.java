package Rotations;
public class Left {
    public static void main(String[] args) {
        
        //left rotation of an array 2 3 4 5 1
        int arr[] = {10, 20, 30, 40, 50};

        int temp = arr[0];

        for(int i = 0; i < arr.length - 1; i++){
            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = temp;

         for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }

    }
} 
