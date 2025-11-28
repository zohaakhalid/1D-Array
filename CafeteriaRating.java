import java.util.Scanner;
public class CafeteriaRating{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int [] ratings = new int [40];
        int [] freq = new int [11];

        System.out.println("Enter 40 ratings: ");
        for(int i = 0; i<ratings.length; i++){
        ratings[i] = sc.nextInt();
        }

        for(int i = 0; i<ratings.length; i++){
            freq[ratings[i]]++;
        }

        System.out.print("Cafeteria Rating Summary");
        for(int score = 1; score<10; score++){
            System.out.println(score + " stars =" + freq[score] + "votes");
        }
        int sum=0;
        for(int i =0; i<ratings.length; i++)
        sum += ratings[i];

        int max = ratings[0];
        for(int i =0; i< ratings.length; i++)
        if(ratings[i] > max)
        max = ratings[i];

        int min = ratings[0];
        for(int i = 0; i<ratings.length; i++)
        if(ratings[i] < min)
        min = ratings[i];

        System.out.println("Total sum of ratings: " + sum);
        System.out.println("max rating is: " + max);
        System.out.println("min rating is: " + min);
    }
}