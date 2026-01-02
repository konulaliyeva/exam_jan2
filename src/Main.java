public class Main {
    public static void main(String[] args) {
        /*
        1. B
        2.D
        3.C
        4.B
        5.C
        6.D
        7.B
        8.C
        9.B
        10.B
        11.B
        12.B
        13.B
        14.C
        15.C
        16.C
        17.B
        18.B
        19.C
        20.B
         */
        Shape rec = new Rectangle(12,10.5);
        rec.area();
        Shape circle = new Circle(5.5);
        circle.area();
        Person p1 = new Person("Ali", 18);
        Person p2 = new Person("Fidan", 20);
        p1.display();
        p2.display();
       ElectronicsProduct product1 = new ElectronicsProduct(10, "Tv", 2000.5);
       product1.applyDiscount(15.5);
        System.out.println(product1.getFinalPrice());
        WashingMachine machine = new WashingMachine(11, "Arcelik", 750.50, 12);
        machine.extendWarrantyPeriod(10);

        Course course = new Course("Java", "Huseyn Ahmadov", 256);
        course.displayCourseDetails();
        OnlineCourse onlineCourse = new OnlineCourse("Java", "Huseyn Ahmadov", 256, "IdTech", 480);
         onlineCourse.displayCourseDetails();
    }
}
