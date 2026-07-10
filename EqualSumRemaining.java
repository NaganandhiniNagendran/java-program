public class EqualSumRemaining {

    public static void main(String[] args) {

        int[] arr = {1, 7, 2, 10, 3, 8, 2};

        int left = 0;
        int right = arr.length - 1;

        int leftSum = arr[left];
        int rightSum = arr[right];

        while (left + 1 < right) {

            if (leftSum < rightSum) {
                left++;
                leftSum += arr[left];
            }
            else if (leftSum > rightSum) {
                right--;
                rightSum += arr[right];
            }
            else { 
                if (left + 1 < right) {
                    break;
                }
            }
        }
        if (leftSum == rightSum) {
            System.out.println("Equal Sum = " + leftSum);

            System.out.print("Remaining Elements: ");
            for (int i = left + 1; i < right; i++) {
                System.out.print(arr[i] + " ");
            }
        } else {
            System.out.println("No partition found.");
        }
    }
}