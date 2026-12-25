package Collections;
import java.util.*;

class AttananceTrack {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        List<String> store = new ArrayList<>();

        int student = scan.nextInt();
        for(int i=0;i<student;i++) {
            String name = scan.next();
            store.add(name);
        }
        
        int removestd = scan.nextInt();
        for(int i=0;i<removestd;i++) {
            String name = scan.next();
            store.remove(name);
        }

        System.out.println(String.join(", ", store));
    }
}
