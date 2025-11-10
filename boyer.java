import java.util.*;

public class boyer {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the String : ");
        String text = sc.nextLine();
        System.out.println("Enter the pattern :");
        String pattern = sc.nextLine();

        int m = text.length();
        int n = pattern.length();
        Map <Character,Integer> badmap = new HashMap<>();

        for (int i = 0; i < n-1; i++) {
            badmap.put(pattern.charAt(i),Math.max(n-i-1,1));
        }

        int index = n-1;
        while(index<m){
            int i = index ;
            int j= n-1 ;
            while(j>=0){
                if(pattern.charAt(j)==text.charAt(i)){
                    i--;
                    j--;
                }
                else{
                    if(badmap.containsKey(text.charAt(i))){
 index = index + badmap.get(text.charAt(i));
                    }else{
                        index = index + n;
                    }
                    break ;
                }
            }
             if(j<0){
                    System.out.println(i+1);
                    break;
                }
        }
    }
}
