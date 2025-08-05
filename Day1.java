import java.util.Scanner;
public class Day1 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        
        while(true){
        System.out.println("Enter a Number");
        int num1=scanner.nextInt();
        System.out.println("Enter a Number");
        int num2=scanner.nextInt();
        Boolean flag=true;
        while (flag) {
              System.out.println("Enter your choice \n 1.addition \n 2.subtraction \n 3.division \n 4.multiplication  \n 5.exit");
              int num=scanner.nextInt();

            switch (num) {
                case 1:System.out.println(addition(num1, num2));
                    
                    break;
            
                    case 2:  System.out.println( subtraction(num1, num2));
                    break;
                     case 3:System.out.println( division(num1, num2));
                    break;
                     case 4: System.out.println( multiplication(num1, num2));
                    break;
                     case 5: flag=false;
                     break;
                default: System.out.println("Enter the right choice");
                    break;
            }
            
        }
    }
    }

      
    
      public static String addition(int num1,int num2){
            int result=num1+num2;
            return "The addition of two numbers is " + result ;
        }
        public static String subtraction(int num1,int num2){
            int result=num1-num2;
            return "The subtraction of two numbers is " + result ;
        }
        public static String division(int num1,int num2){
            int result=num1/num2;
            return "The division of two numbers is " + result ;
        }
        public static String multiplication(int num1,int num2){
            int result=num1*num2;
            return "The ultiplication of two numbers is " + result ;
        }
}
