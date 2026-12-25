public class Div_five{
public static void main(String[]args){
int count=0;
for (int i=2; i<100 ; i++) {
   if (i%5==0){
       count=count+1;
       }
 }
System.out.println("Number of numbers divisible by 5 between 1 and 100=" +(count));

}
}
