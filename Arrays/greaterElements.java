public class greaterElements {
    public static void main(String[] args){

        int[] arr = {4, 5, 6, 2, 1, 10};
        int n = arr.length;
        int great = 5;
        int count = 0;

        for (int i=0; i<n; i++){
            if(arr[i] > great){
                count++;
            }
        }
        System.out.println("The number of elements greater than " + great + " is: " + count);
        System.out.print("\nThe elements are: ");

        for(int i=0; i<n; i++){
            if(arr[i] > great){
                System.out.print(arr[i] + ", ");
            }
        }


    }
}
