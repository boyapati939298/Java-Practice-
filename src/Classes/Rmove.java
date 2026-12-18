package Classes;
import java.util.*;

class Remove {
    public static void main(String[] args) {
        List<Integer> Marks= new ArrayList<>();
        Marks.add(84);
        Marks.add(55);
        Marks.add(76);
        Marks.add(55);
        Marks.add(91);
        System.out.println("Final Marks List: "+Marks);
        // remove the marks index at 2
        Marks.remove(2);
        System.out.println("After removing element at index 2 (76) : " + Marks);
        Marks.remove(Integer.valueOf(55));
        System.out.println("After removing the value 55: " + Marks);

    }
}