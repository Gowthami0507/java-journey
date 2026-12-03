public class N {
    public static void main(String[] args) {
        int nums[]={1,9,3};
        int n=nums.length;
        int sum=(n*(n+1))/2;
        for(int i=0;i<nums.length;i++){
            sum=sum-nums[i];
        }
       // return sum;
        System.out.print(sum);
    }
}
