public class perimeter {
    public static void main(String[] args) {

        double length = 10.5;
        double width = 10.5;

        double area = length * width;
        double perimeter = 2 * (length + width);

        System.out.println("Length = " + length);
        System.out.println("Width = " + width);
        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);

        if (length == width) {
            System.out.println("It is a square.");
        } else {
            System.out.println("It is not a square.");
        }

    }
}