import java.util.*; 

public class brute {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the String");
        String text = sc.nextLine();

        System.out.println("enter the pattern for match");
        String pattern = sc.nextLine(); 

        for (int index = 0; index<text.length(); index++) {
            int i = index ;
            int j = 0 ;
        
            while(j<pattern.length()&&i<text.length()){
                if(pattern.charAt(j)==text.charAt(i)){
                    i++;
                    j++;
                } else{
                    break ;
                }
            }

            if(j==pattern.length()){
                System.out.println("found at "+ index);
            }
            
        }
    }
}