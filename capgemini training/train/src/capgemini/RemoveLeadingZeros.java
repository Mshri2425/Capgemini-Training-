package capgemini;

public class RemoveLeadingZeros {
    public static void main(String[] args) {
        String str = "000123450";
        String result = removeLeadingZeros(str);
        System.out.println("After removing leading zeros: " + result);
    }

    public static String removeLeadingZeros(String str) {
        return str.replaceFirst("^0+(?!$)", "");
    }
}