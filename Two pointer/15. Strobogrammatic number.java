import java.util.HashMap;
import java.util.Scanner;
class Main
{
    public static boolean functiona(String s) 
    {
        HashMap<Character, Character> map = new HashMap<>();

        map.put('0', '0');
        map.put('1', '1');
        map.put('6', '9');
        map.put('8', '8');
        map.put('9', '6');

        int i = 0;
        int j = s.length() - 1;

        while (i <= j) 
        {
            char left = s.charAt(i);
            char right = s.charAt(j);

            if (!map.containsKey(left)) {
                return false;
            }

            if (map.get(left) != right) {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your string : ");
        String str= sc.nextLine();

        boolean ans = functiona(str);
        System.out.println(ans);
        sc.close();
    }
}
