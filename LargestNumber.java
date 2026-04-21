import java.util.Scanner;
public class LargestNumber{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] nums = new int[5];

        for(int i=0; i < nums.length; i++){
            System.out.println("Input value for index" +i);
            nums[i]=sc.nextInt();
        }
        int max =nums[0];
        for (int i=0; i < nums.length; i++){
            if(nums[i] > max){
                max=nums[i];
            }
        }
        System.out.println("lagest value"+max);
    }
}