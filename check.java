public class check {

    // 線性搜尋 function
    public static int linearSearch(int[] arr, int target) {
        // 從頭到尾逐一比對
        for (int i = 0; i < arr.length; i++) {

            System.out.println("檢查 arr[" + i + "] = " + arr[i]);

            // 如果找到
            if (arr[i] == target) {
                return i;  // 回傳找到的位置
            }
        }
        return -1; // 找不到就回傳 -1
    }


    public static void main(String[] args) {

        int[] numbers = {5, 2, 8, 10, 3, 7};
        int target = 10;

        int result = linearSearch(numbers, target);

        if (result != -1) {
            System.out.println("找到！目標在 index = " + result);
        } else {
            System.out.println("找不到這個數字");
        }
    }
}
    

