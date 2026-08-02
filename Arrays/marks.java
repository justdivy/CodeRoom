public class marks {
    public static void main(String args[]){
        int[] marks = {100, 90, 85, 50, 36, 7};

        for(int i=0; i<marks.length; i++){
            if(marks[i] < 50){
                System.out.println(marks[i] + " ");
                System.out.println(i + " ");
            }
        }

    }
}
