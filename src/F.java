public class F {
    public static void main(String[] args){
        int a[]={10,29,40,90,34};
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum=sum+a[i];
            System.out.println(sum);
        }
        int average=sum/a.length;
        System.out.println("Average:"+average);
    }
}
