public class L {
    public static void main(String[] args){
            int a[]={10,30,60,80,19};
            int max=a[0];
            int min=a[0];
            for(int i=0;i<5;i++) {
                if (a[i] > max) {
                    max = a[i];
                    System.out.println("max:"+max);
                } else if (a[i] < min) {
                    min = a[i];
                    System.out.println("min:"+min);
                } else {
                    System.out.println();
                }
            }
        }
    }

