// Archivo: Main.java
public class Main {
    public static void main(String[] args) {
        // Creamos un array de tipo Animal
        Animal[] misAnimales = new Animal[3];
        // Pero lo llenamos con objetos de sus subclases
        misAnimales[0] = new Perro();
        misAnimales[1] = new Gato();
        misAnimales[2] = new Animal(); // Un animal genérico
        // El bucle mágico del polimorfismo
        for (Animal cualquiera : misAnimales) {
            // No necesitamos saber qué tipo de animal es.
            // Java se encarga de llamar al método correcto en tiempo de ejecución.
            cualquiera.hacerSonido();
        }

        for (int index = 0; index < misAnimales.length; index++) {
            misAnimales[index].hacerSonido();
        }
    }
}