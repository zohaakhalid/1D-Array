public class CopyArray {
    public static void main(String[] args) {
        int [] array = { 1, 2, 3, 4, 5};
        int [] copy = new int[array.length];

        for(int i =0; i<array.length; i++)
        copy [i] = array[array.length-1-i];
        
        for(int i = 0; i<copy.length; i++)
        System.out.print(copy[i] + " ");
    }
}