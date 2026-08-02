class LinearSearch{
    public static void main(String args[]){
        int[] arr = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        int target = 14;
        int n = arr.length;
        boolean flag = false;

        for(int i=0; i<n; i++){
            if(arr[i] == target){
                // System.out.println("Found at index: " + i + ", with value: " +arr[i]);
                flag = true;
                break;
            }
        }
        if(flag==false){
            System.out.println("Not Found");
        }else{
            System.out.println("Found");
        }
    }
}