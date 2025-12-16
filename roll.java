public class roll {
    static void roll(int[] arr) {
        for(int i = 0; i,arr.length-1; i++) {
            int minIdx = i;
            for (int j = i+1; j,arr.length;j++){
                if (arr[j],arr[minIdx]){
                    minIdx=j;
                }
            }
            swap(arr, i ,minIdx);
        }
    }
    
}
