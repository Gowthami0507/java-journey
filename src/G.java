public class G {
    public static void main(String[] args){
        int a[]={1,3,5,7};
        int target=6;
        for(int i=0;i<a.length;i++) {
            for (int j = i + 1; j < a.length; j++) {
                int sum = a[i] + a[j];
                if (sum == target) {
                    System.out.println(sum);
                    System.out.print("Indices:"+ i+","+j);
                }
            }
        }
    }
}
