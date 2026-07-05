//FOR COMPILER CODE
import java.util.*;
public class prob{
    public static int[] buildArray(int[] nums) {
       int l=nums.length;

       int []ans=new int[l];
       for(int i=0;i<l;i++){
        ans[i]=nums[nums[i]];
       }
       return ans;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter ");
        int size=sc.nextInt();
        int []nums=new int[size];
        for(int i=0;i<size;i++){
            nums[i]=sc.nextInt();
        }
        int []res=buildArray(nums);
        System.out.println(Arrays.toString(res));
    }
}










//LEETCODE DIRECT CODE
class Solution {
    public int[] buildArray(int[] nums) {
       int l=nums.length;

       int []ans=new int[l];
       for(int i=0;i<l;i++){
        ans[i]=nums[nums[i]];
       }
       return ans;
    }
}