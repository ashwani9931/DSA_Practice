import java.util.Stack;

public class path_checker {

public static String path(String str){
    String[] parts=str.split("/");
    Stack<String>  s=new Stack<>();
    for(int i=0;i<parts.length;i++){
        String ch=parts[i];
        if(ch.equals("")|| ch.equals(".")){
            continue;
        }
        else if(ch.equals("..") ){
            if(!ch.isEmpty()){
                s.pop();
            }
        }
        else{
            s.push(ch);
        }
    }
    return "/"+String.join("/", s);

}
    public static void main(String[] args) {
        String str="/a/b/c/../../d/";
        System.out.println(path(str));
    }
}
