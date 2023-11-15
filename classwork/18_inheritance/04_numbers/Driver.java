public class Driver {
    public static void main(String[] args) {
        RealNumber x = new RealNumber(0.5);//prints as "0.5"
        RealNumber y = new RealNumber(5);//prints as "5.0"
        RealNumber a = new RationalNumber(2,6);//prints as "3/2"
        RealNumber b = new RationalNumber(-5,3);//prints as "1/2"
        RealNumber c = new RationalNumber(-5,-3);//prints as "0"

        System.out.println(x);
        System.out.println(y);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);

        // RealNumber

        System.out.println(x.add(y));
        System.out.println(x.multiply(y));
        System.out.println(x.divide(y));
        System.out.println(x.subtract(y));

        System.out.println(x.getValue());
        System.out.println(x.toString());

        // RationalNumber
        RationalNumber num = new RationalNumber(4, 1);
        RationalNumber num2 = new RationalNumber(1, 2);
        System.out.println(num.toString());

        System.out.println(num.multiply(num2));
        System.out.println(num.divide(num2));
        System.out.println(num.add(num2));
        System.out.println(num.subtract(num2));
    }
}
