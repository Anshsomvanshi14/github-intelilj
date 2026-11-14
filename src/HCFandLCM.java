public class HCFandLCM {
    public static void main(String[] args) {

        int a = 24;
        int b = 36;

        int num1 = a;
        int num2 = b;

        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }

        int hcf = num1;
        int lcm = (a * b) / hcf;

        System.out.println("HCF = " + hcf);
        System.out.println("LCM = " + lcm);
    }
}
