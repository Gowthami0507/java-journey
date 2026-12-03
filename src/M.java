public class M {
    public static void main(String[] args) {
        int j = 0;
        int nums[] = {1, 0, 2, 0, 3, 0, 4, 5, 6, 7};
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j] = nums[i];
                j++;
                // System.out.print(j);
            }
        }
        while (j < nums.length) {
            nums[j] = 0;
            j++;
        }
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}






