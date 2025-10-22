/**
 * Clase que representa una coordenada en el plano de la ciudad.
 * 
 * Cada coordenada está formada por dos enteros (x, y), que deben estar
 * dentro del rango permitido (de 0 a 10, inclusive).
 * 
 * Esta clase se utiliza para posicionar vehículos y bases en el sistema,
 * así como para calcular distancias y tiempos de viaje entre puntos.
 * 
 * Incluye validación de límites, cálculo de distancia euclídea y estimación de tiempo.
 * 
 * @author Jose Carlos Rodríguez Cañas
 * @version 1.0
 */
public class Coordenada {

    private int x;
    private int y;

    /** Límite mínimo y máximo permitido para el eje X. */
    public static final int MIN_X = 0;
    public static final int MAX_X = 10;

    /** Límite mínimo y máximo permitido para el eje Y. */
    public static final int MIN_Y = 0;
    public static final int MAX_Y = 10;

    // ---------------- Constructor ----------------

    /**
     * Crea una nueva coordenada con valores validados entre 0 y 10.
     * 
     * @param x Valor horizontal.
     * @param y Valor vertical.
     * @throws IllegalArgumentException si los valores están fuera del rango permitido.
     */
    public Coordenada(int x, int y) {
        if (!esValida(x, y)) {
            throw new IllegalArgumentException("Coordenadas fuera del rango permitido (0,0)-(10,10)");
        }
        this.x = x;
        this.y = y;
    }

    // ---------------- Getters y Setters ----------------

    /** Devuelve el valor actual de X. */
    public int getX() {
        return x;
    }

    /**
     * Establece un nuevo valor para X, siempre que esté dentro del rango permitido.
     * 
     * @param x Nuevo valor horizontal.
     * @throws IllegalArgumentException si el valor está fuera del rango.
     */
    public void setX(int x) {
        if (!esValida(x, this.y)) {
            throw new IllegalArgumentException("Valor X fuera del rango permitido");
        }
        this.x = x;
    }

    /** Devuelve el valor actual de Y. */
    public int getY() {
        return y;
    }

    /**
     * Establece un nuevo valor para Y, siempre que esté dentro del rango permitido.
     * 
     * @param y Nuevo valor vertical.
     * @throws IllegalArgumentException si el valor está fuera del rango.
     */
    public void setY(int y) {
        if (!esValida(this.x, y)) {
            throw new IllegalArgumentException("Valor Y fuera del rango permitido");
        }
        this.y = y;
    }

    // ---------------- Utilidades matemáticas ----------------

    /**
     * Calcula la distancia euclídea entre esta coordenada y otra.
     * 
     * @param otra Coordenada destino.
     * @return Distancia en unidades del plano.
     */
    public double distanciaA(Coordenada otra) {
        int dx = this.x - otra.x;
        int dy = this.y - otra.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    /**
     * Estima el tiempo de viaje desde esta coordenada hasta otra.
     * Se calcula como 0.5 minutos por unidad de desplazamiento.
     * 
     * @param destino Coordenada destino.
     * @return Tiempo estimado en minutos.
     */
    public double tiempoViajeAMinutos(Coordenada destino) {
        return 0.5 * (Math.abs(this.x - destino.x) + Math.abs(this.y - destino.y));
    }

    // ---------------- Representación y comparación ----------------

    /**
     * Devuelve una representación textual de la coordenada en formato (x, y).
     */
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    /**
     * Compara dos coordenadas por igualdad de valores x e y.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordenada)) return false;
        Coordenada c = (Coordenada) o;
        return this.x == c.x && this.y == c.y;
    }

    /**
     * Genera un código hash único para cada coordenada, útil en estructuras como HashMap.
     */
    @Override
    public int hashCode() {
        return x * 31 + y;
    }

    // ---------------- Validación ----------------

    /**
     * Verifica si las coordenadas (x, y) están dentro del rango permitido.
     * 
     * @param x Valor del eje horizontal.
     * @param y Valor del eje vertical.
     * @return true si ambas coordenadas están entre 0 y 10, inclusive.
     */
    public static boolean esValida(int x, int y) {
        return x >= MIN_X && x <= MAX_X && y >= MIN_Y && y <= MAX_Y;
    }
}
