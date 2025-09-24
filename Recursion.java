import java.util.Scanner;
public class Recursion{
    public static int count(String str, char c){
        int counter = 0;
        //base case
        if(str.length()==0){
            return 0;
        }
        //processing the first character
        if(str.charAt(0)==c){
            counter++;
        }
        //recursive call on str except the first character
        return counter + count(str.substring(1),c);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = input.nextLine();
        System.out.println("Enter a letter: ");
        char c = input.nextLine().charAt(0);
        System.out.println(count(str, c));
    }
    public static void permutations(String str){
        permutations("",str);
    }
    //helper method
    public static void permutations(String perm,String str){
        if(str.length()==0){
            System.out.println(perm);
        }
        for(int i=0;i<str.length();i++){
            String new_perm = perm+str.charAt(i);
            String new_str = str.substring(0,i)+str.substring(i+1);
            //recursive call
            permutations(new_perm,new_str);
        }
    }
}
