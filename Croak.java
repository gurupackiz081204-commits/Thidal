import java.util.Scanner;

public class Croak {
    public static int minNumberOfFrogs(String s) {
        int c = 0, r = 0, o = 0, a = 0;
        int active = 0;
        int max = 0;
        for (char ch : s.toCharArray()) {
        if (ch == 'c') {
            c++;
            active++;
            max = Math.max(max, active);
        }
        else if (ch == 'r') {
            if (c == 0) return -1;
            c--;
            r++;
        }
        else if (ch == 'o') {
            if (r == 0) return -1;
            r--;
            o++;
        }
        
        else if (ch == 'a') {
            if (o == 0) return -1;
                o--;
                a++;
        }
        else if (ch == 'k') {
            if (a == 0) return -1;
            a--;
            active--;   
        }
    }
    if (active != 0) return -1;
        return max;
    
}

    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter croak string:");
        String s = sc.nextLine();
        System.out.println("Output: " + minNumberOfFrogs(s));
    }
}
    

