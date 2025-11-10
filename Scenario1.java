import java.util.Scanner;
public class Scenario1{
    public static void main(String[] args){
        int [] oldStudent=new int[20];

        for(int i=0;i<oldStudent.length;i++) {
            oldStudent[i] = 1000 + i;
        }int [] news=coppier(oldStudent);
            for(int b=0;b<oldStudent.length;b++){
                System.out.println(" O "+oldStudent[b]);
            }
            for(int c=0;c<news.length;c++){
                System.out.println(" N "+news[c]);
        }

        }public static int[] coppier(int [] array){
        int[] newsize=new int [42];
        for(int a=0;a< array.length;a++){
            newsize[a]=array[a];
        }return newsize;
    }
}

