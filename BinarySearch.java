public class BinarySearch {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        int target = 5;
        int left = 0;
        int right = nums.length - 1;
        int result = binarySearch(nums, target, left, right );

        if(result != -1)

            System.out.println("The element found at index: " + result);

        else

            System.out.println("Element not found");

    }
    
      public static int binarySearch(int[] nums, int target, int left, int right){
            
            while(left <= right){
                int mid = (left + right)/2;
                if(nums[mid] == target){
                    return mid;
                } else if (nums[mid]  < target){
                    left = mid + 1;
                }

                else 
                right = mid - 1;
            }

            return -1;
        }

}
