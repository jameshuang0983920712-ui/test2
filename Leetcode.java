public class Leetcode {

    public static void main(String[] args) {
        String[] strs = new String[] {
            "flower","flow","flight"
        };

        int min_len = 0;
        for ( int i = 0; i <strs.length; i++) {
            min_len=Math.min(strs[i].length(), min_len);
        }

    for (int i =0; i< min_len; i++){
        
        for(int j=0; i< strs.length;i++){

            if( strs[0] == strs[j]){
                System.out.println(strs[0]+","+strs[j]+"不一樣!");
            }
        }
    }

    
    }
    
}
