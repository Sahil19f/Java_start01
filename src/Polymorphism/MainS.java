package Polymorphism;

public class MainS {
    static void main(String[] args) {
//        Calculator S = new Calculator();
//        System.out.println(S.add(22, 55));
//        System.out.println(S.add(22, 55, 66));
//        System.out.println(S.add(22, 55, 60, 70.3));

        //Runtime Polymorpshim
        Circle c = new Circle();
        doDrawingStuff(c);
        c.draw();
        Rect r = new Rect();
        doDrawingStuff(r);
        r.draw ();

    }
    public  static void doDrawingStuff(Shape s){
        s.draw();

    }
}
