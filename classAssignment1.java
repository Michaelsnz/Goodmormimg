import java.util.Scanner;

public class classAssignment1{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your current score: ");
        int score = input.nextInt();

        if (score>1&&score<100){

            if(score >= 70){
                System.out.print("Grade A");
            }else if(score >= 60){
                System.out.print("Grade B");
            }else if (score >= 50){
                System.out.print("Grade C");
            }else if(score >= 40){
                System.out.print("Grade D");
            }else{
                System.out.print("Fail");
            }
        }else {
            System.out.print("Invalid score. Please enter a score that is within range");
        }
        input.close();
    } 
}
/*End of code */