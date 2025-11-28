public class ModifyArray {
    public static void modify(int[] a){
    for(int i = 0; i<a.length; i++){
        a[i] = a[i]*3;
    }
    }
    public static void main(String[] args){
        int [] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        modify(array);

        System.out.println("Modified Array is: ");
        for(int i =0; i< array.length; i++)
        System.out.println( array[i] + " ");
    }
}