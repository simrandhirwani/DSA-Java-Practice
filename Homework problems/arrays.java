public class arrays {
//      Given an array of integers, print all its elements.
// 2) Calculate the sum of all elements in an integer array.
// 3) Find the largest element in an integer array.
// 4) Find the smallest element in an integer array.
// 5) Check if a specific number exists in an array. If it does, tell its index.
// 6) Count how many times a specific number appears in an array.
// 7) Write a program that takes an array of temperatures (e.g., double[] temperatures = {25.5, 28.1, 30.0, 27.8, 29.5};) and counts how many days the temperature was above 29.0.

// 8) Reverse the order of elements in an array.
// 9) Determine if an array of numbers is sorted in ascending order.
// 12)Find the second largest element in an array.

// 13)Given an array of integers and a target sum, 
// find if there exists a pair of elements in the array that add up to the target sum.
    public static void printarr(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void sum(int arr[]){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum += arr[i];
        }
        System.out.println("sum is "+sum);
    }

    public static int largest(int arr[]){
        int max=Integer.MIN_VALUE; //same logic if smallest initialize with the integer.max value so works for negative too
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    public static int frequency(int arr[], int target){
        int count = 0;
        for(int i = 0;i<arr.length;i++){
            if(arr[i]==target){
                count++;
            }
        }
        return count;
    }
    public static int pairsum(int arr[],int target){
        int pair=0;
        for(int i = 0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    pair++;
                }
            }
        }
        return pair;
    }

    public static int secondlargest(int arr[]){
        int secondmax=0;
        int max = largest(arr);
        for(int i = 0;i<arr.length;i++){
           for(int j = i+1;i<arr.length;i++){
            if(arr[i]>arr[j]&& arr[i]<max){
                secondmax = arr[i];
            }
           }
        }
        return secondmax;

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        System.out.println(secondlargest(arr));
        System.out.println(pairsum(arr, 0));
    }
}
