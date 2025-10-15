import java.util.*;
public class stackP {

    public static boolean palindrome(LinkedList<Character> l){
        Stack<Character> s=new Stack<>();

        for(int i=0;i<l.size();i++){

            s.push(l.get(i));
        }
        for(int i=0;i<l.size();i++){
            if(l.get(i) !=s.pop()){
                return false;
            }

            
        }
       return true;
    }

   
    
    public static void main(String[] args) {
        LinkedList<Character> l=new LinkedList<>();
        l.add('a');
        l.add('b');
        l.add('c');
        l.add('b');
        l.add('e');
        for(int i=0;i<l.size();i++){
            System.out.println(l.get(i)+" ");
        }
        System.out.println(palindrome(l));
    }
}
