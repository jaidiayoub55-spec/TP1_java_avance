public class AppFigure {
    public static void main(String[] args) {
        Cercle cercle = new Cercle("cercle",5.5);
        Rectangle rectangle = new Rectangle("Rectangle",8,4);
        cercle.afficherDetails();
        System.out.println();
        rectangle.afficherDetails();
    }
}
