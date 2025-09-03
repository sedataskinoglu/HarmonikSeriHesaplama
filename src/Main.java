
public class Main {
    public static void main(String[] args) {
     int sum=0;
     int[] numbers ={1,2,3,4};

     for (int i=0 ; i < numbers.length ; i++){
         sum  += 1 / numbers[i];
     }
        double average = numbers.length/sum;
        System.out.println("Sayilarin harmonik ortalamasi: " +average);

    }
}