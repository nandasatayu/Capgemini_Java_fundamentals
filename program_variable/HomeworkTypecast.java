package program_variable;

public class HomeworkTypecast {
    public static void main(String[] args) {

        byte b = 65;

        int i = b;          
        float f = b;        
        long l = b;         
        short s = b;        
        char c = (char) b; 

        System.out.println(b);
        System.out.println(i);
        System.out.println(f);
        System.out.println(l);
        System.out.println(s);
        System.out.println(c); 
}
    
}