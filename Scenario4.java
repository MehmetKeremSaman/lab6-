import java.util.Random;
import java.util.Scanner;
public class Scenario4{
    public static void main(String[] args){
        Random r=new Random();
        int[] arr= new int [30];
        for(int i=0;i<arr.length;i++){
            arr[i]=r.nextInt(100)+1;

        }
        int peakcalculator=0;;
        int peakest=0;
        for(int i=1;i< arr.length-1;i++){
            if(arr[i]>arr[i-1] && arr[i]>arr[i+1]){
                System.out.println("Zirve değeri: " + arr[i]);
                peakcalculator++;
            }if(arr[i]>peakest){
                peakest=arr[i];

            }
        }System.out.println("Total number of peak: " + peakcalculator);
        System.out.println("The tallest peak: " + peakest);
    }
}