public class RemoveSpaces {
    public static void main(String[] args) {

        String s = "I am Bharath Raj";
        String result = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch != ' ') {
                result = result + ch;
            }
        }

        System.out.println(result);
    }
}
