package abs;
import java.lang.annotation.Target;
public class Linear_Search {
    public static void main(String[] args) {

        int [] array ={12,23,45,65,68,78,89};
        int Target = 89;
        for (int i = 0; i <  array.length ; i++) {
            if (array[i] ==Target){
                System.out.println("Target is found at "+i);
                break;
            }
        }


    }
}
