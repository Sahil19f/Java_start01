package JavaCollection_fk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class List_or_Collection {
    static void main(String[] args) {


        // List orr Collection -> interface

        // ArrayList ->  concrete class
        ArrayList<Integer> list = new ArrayList<>();

        // add
        list.add(22);
        list.add(23);
        list.add(34);
        System.out.println(list);
        list.add(40);
        System.out.println(list);

        list.remove(0);
        System.out.println(list);

        // addAll
        List<Integer> list2 = new ArrayList();
        list2.add(101);
        list2.add(103);
        list.addAll(list2);
        System.out.println(list);
        list.removeAll(list2);
        System.out.println(list);

        System.out.println(list.size());

        System.out.println("printing list2! "+ list2);
        list2.clear();
        System.out.println(list2.size());

        // I want to traverse list using iterator

        Iterator<Integer> iterator = list.iterator();
        while(iterator.hasNext()){
            System.out.println("Element: "+ iterator.next());

        }
        List<Integer>list3 = new ArrayList<>();
        list3.add(20);
        list3.add(12);
        list3.add(14);
        System.out.println(list3.get(2));
        System.out.println("before set: "+ list3);
        list3.set(0,100);
        System.out.println("after set:"+list3);

        // Collection <Integer> collection = new ArrayList<>():


        // to Array

        Object[]arr = list.toArray();
        for(Object obj : arr){
            System.out.println(obj);
        }

        // contains
        System.out.println(list3.contains(100));

        list.add(12);
        list.add(6);
        System.out.println("Printing Entire List: "+ list);

        // SORT AN  ARRAY

        Collections.sort(list);
        System.out.println("Printing Entire list: "+ list);
//linklist
        // HW -> how can we sort in descending order

        ArrayList<Integer>newList = (ArrayList<Integer>)list.clone();

//        Collections.reverse(list);

        System.out.println("Printing Entire newList:- "+ newList);
        ArrayList<Integer>marks = new ArrayList<>();
        marks.ensureCapacity(100);
        System.out.println(marks.isEmpty());

        System.out.println(newList.indexOf(40));








    }
}