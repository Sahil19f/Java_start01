package Functions;

public class Syntax_Adv {
    public static void shravan(){
        karan();
        System.out.println("kushi");

    }
    public static void main(String[]args){
        riyanshi();

    }
    public static void karan(){
        System.out.println("Yashika");

    }
    public static void riyanshi(){
        karan();
        shravan();
        System.out.println("Ajay");
        shravan();
    }
}
// Yashika,Yashika, kushi , Ajay , Yashika , kushi