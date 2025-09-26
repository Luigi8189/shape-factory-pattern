public class Main {
    public static void main(String[] args) {

        Shape cerchio = ShapeFactory.createShape(ShapeFactory.ShapeType.CERCHIO);
        Shape rettangolo = ShapeFactory.createShape(ShapeFactory.ShapeType.RETTANGOLO);
        Shape triangolo = ShapeFactory.createShape(ShapeFactory.ShapeType.TRIANGOLO);

        cerchio.draw();
        rettangolo.draw();
        triangolo.draw();

    }
}