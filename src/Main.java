public class Main {
    public static boolean isValidAge(int age){
        return age>15 && age<45;
    }
    public static double average(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        return (double) sum/arr.length;
    }
    public static void main(String[] args) {
           Car car1 = new Car();
           car1.brand="Mers";
           car1.price=7000000;
           car1.year=2015;
           System.out.println(car1.brand +" costs "+car1.price+" and the year of publishing in " +car1.year );
       System.out.println(isValidAge(16));
       int a[]={4,5,6,7};
       System.out.println(average(a));
        }
    }
