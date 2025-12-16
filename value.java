public class value {
    public static void main(String[] args) {
        

        int[] values =new int[]{
        5,6,7,10,20,1

        };

        int min = Integer.MAX_VALUE;
        for (int i = 0; i <values.length; i++){
            if(values[i]<min){
                min=values[i];
            }
        }
        System.out.println(min);
    }

    
}
