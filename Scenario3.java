import java.util.Random;
public class Scenario3 {
    public static void main(String[] args){
        Random r=new Random();
        int sunny=0;
        int cloudy=0;
        int rainy=0;
        int stormy=0;
        String [] probabilitystore={"Sunny","Sunny","Sunny","Sunny","Cloudy","Cloudy","Cloudy","Rainy","Rainy","Stormy"};
         int weathernumber=1000000;
         for(int i=0; i<weathernumber;i++){
             int b=r.nextInt(10);
             String a=probabilitystore[b];
             if (a.equals("Sunny")) {
                 sunny++;

             }else if(a.equals("Cloudy")){
                 cloudy++;


             }else if(a.equals("Rainy")){
                 rainy++;
             }else
                 stormy++;

         }double sunnypercent= (double) sunny/weathernumber*100;
        double cloudypercent=(double) cloudy/weathernumber*100;
        double rainypercent=(double)  rainy/weathernumber*100;
        double stormypercent=(double) stormy/weathernumber*100;
        System.out.println("Weather Results:");
        System.out.printf("Sunny days: %d ---> sunnypercent %.2f%% \n",sunny,sunnypercent);
        System.out.printf("Cloudy days: %d ---> cloudypercent %.2f%% \n ",cloudy, cloudypercent);
        System.out.printf("Rainy days: %d ----> rainypercent %.2f%% \n ",rainy, rainypercent);
        System.out.printf("Stormy days: %d -----> stormypercent %.2f%% \n",stormy , stormypercent);
    }
}
