 class ShapeFactory {
     public enum ShapeType {
         CERCHIO,
         RETTANGOLO,
         TRIANGOLO
     }

     public static Shape createShape(ShapeType type) {
         switch (type) {
             case CERCHIO:
                 return new Cerchio();
             case RETTANGOLO:
                 return new Rettangolo();
             case TRIANGOLO:
                 return new Triangolo();
             default:
                 throw new IllegalArgumentException("Tipo non supportato");
         }
     }
 }