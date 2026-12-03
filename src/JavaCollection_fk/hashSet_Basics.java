package JavaCollection_fk;

import java.util.HashSet;
import java.util.Set;

public class hashSet_Basics {
    static void main(String[] args) {
        Set<Integer> st = new HashSet<>();
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(10);
        st.add(20);
        st.add(20);
        st.add(30);

        System.out.println(st);


    }

}
