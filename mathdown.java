public class mathdown {
    public static void main(String[] args) {
        
        int[] arr = {5, 1, 6, 2, 4, 3};

        bubbleSort(arr);

        // 印出排序結果
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

    // 氣泡排序法
    public static void bubbleSort(int[] array) {
        int n = array.length;

        // 重複 n-1 次
        for (int i = 0; i < n - 1; i++) {

            // 每次把最大的「冒」到最後面
            for (int j = 0; j < n - 1 - i; j++) {

                // 如果前面比後面大 -> 交換
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}
