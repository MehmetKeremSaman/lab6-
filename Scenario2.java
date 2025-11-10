import java.util.Random;
public class Scenario2{
    public static void main(String[] args){
        Random r=new Random();
        int arraysize=r.nextInt(11)+10;
        int [] originalarr=new int[arraysize];
        for(int i=0;i< originalarr.length;i++){
            originalarr [i]=r.nextInt(100);
        }System.out.print("Original Array: [");
        for(int i=0;i< originalarr.length;i++){
            System.out.println(" " +originalarr[ i]);

        }int [] Answer=rotated(originalarr);
        System.out.println("ROTATED ARRAY[");
        for(int i=0;i< originalarr.length;i++){
            System.out.println(" " + Answer[i]);
        }




    }public static int [] rotated(int [] a){
      int lastvalue  =a [a.length-1];
      int [] rotatedarr= new int[a.length];
      for(int i=a.length-2;i>=0;i--){
           rotatedarr[i+1]=a [i] ;

      } rotatedarr[0]=lastvalue;
      return rotatedarr;
    }
}

